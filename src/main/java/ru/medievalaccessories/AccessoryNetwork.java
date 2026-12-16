package ru.medievalaccessories;

import java.util.UUID;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.Event;

public final class AccessoryNetwork {
    private static final String PROTOCOL = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(MedievalAccessories.MOD_ID, "main"),
        () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals
    );
    private static int packetId = 0;
    private AccessoryNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(SetAccessoryC2S.class, packetId++, net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER)
            .encoder((msg, buf) -> buf.writeUtf(msg.key))
            .decoder(buf -> new SetAccessoryC2S(buf.readUtf(32)))
            .consumerMainThread((msg, ctx) -> {
                NetworkEvent.Context context = ctx.get();
                ServerPlayer player = context.getSender();
                if (player != null && isValid(msg.key)) {
                    player.getPersistentData().putString("medievalaccessories:selected", msg.key);
                    CHANNEL.send(PacketDistributor.ALL.noArg(), new AccessoryStateS2C(player.getUUID(), msg.key));
                }
                context.setPacketHandled(true);
            }).add();

        CHANNEL.messageBuilder(AccessoryStateS2C.class, packetId++, net.minecraftforge.network.NetworkDirection.PLAY_TO_CLIENT)
            .encoder((msg, buf) -> { buf.writeUUID(msg.playerId); buf.writeUtf(msg.key); })
            .decoder(buf -> new AccessoryStateS2C(buf.readUUID(), buf.readUtf(32)))
            .consumerMainThread((msg, ctx) -> {
                NetworkEvent.Context context = ctx.get();
                ru.medievalaccessories.client.ClientAccessoryData.set(msg.playerId, msg.key);
                context.setPacketHandled(true);
            }).add();
    }

    private static boolean isValid(String key) {
        return key.isEmpty() || key.equals("elf_ears") || key.equals("demon_horns") ||
            key.equals("crown") || key.equals("royal_circlet") || key.equals("laurel_wreath") ||
            key.equals("wizard_hat") || key.equals("headband") || key.equals("deer_antlers");
    }

    public static void sendSelection(String key) {
        CHANNEL.sendToServer(new SetAccessoryC2S(key));
    }

    public static void syncPlayer(ServerPlayer recipient, ServerPlayer subject) {
        String key = subject.getPersistentData().getString("medievalaccessories:selected");
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> recipient), new AccessoryStateS2C(subject.getUUID(), key));
    }

    public record SetAccessoryC2S(String key) {}
    public record AccessoryStateS2C(UUID playerId, String key) {}

    @Mod.EventBusSubscriber(modid = MedievalAccessories.MOD_ID)
    public static class ServerEvents {
        @SubscribeEvent
        public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
            if (!(event.getEntity() instanceof ServerPlayer joining)) return;
            for (ServerPlayer online : joining.server.getPlayerList().getPlayers()) {
                syncPlayer(joining, online);
            }
            String own = joining.getPersistentData().getString("medievalaccessories:selected");
            CHANNEL.send(PacketDistributor.ALL.noArg(), new AccessoryStateS2C(joining.getUUID(), own));
        }
    }
}
