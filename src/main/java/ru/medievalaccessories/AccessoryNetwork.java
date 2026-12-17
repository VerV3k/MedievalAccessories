
package ru.medievalaccessories;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class AccessoryNetwork {
    private static final String PROTOCOL = "1";
    private static final String DATA_KEY =
        "medievalaccessories:selected";

    private static final Set<String> VALID_KEYS = Set.of(
        "elf_ears",
        "demon_horns",
        "crown",
        "royal_circlet",
        "laurel_wreath",
        "wizard_hat",
        "headband",
        "deer_antlers"
    );

    private static final SimpleChannel CHANNEL =
        NetworkRegistry.newSimpleChannel(
            new ResourceLocation(
                MedievalAccessories.MOD_ID,
                "main"
            ),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals
        );

    private static int packetId = 0;

    private AccessoryNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(
                SetAccessoryC2S.class,
                packetId++,
                NetworkDirection.PLAY_TO_SERVER
            )
            .encoder((msg, buf) ->
                buf.writeUtf(msg.key(), 32)
            )
            .decoder(buf ->
                new SetAccessoryC2S(buf.readUtf(32))
            )
            .consumerMainThread((msg, ctx) -> {
                NetworkEvent.Context context = ctx.get();
                ServerPlayer player = context.getSender();

                if (player != null &&
                    (msg.key().isEmpty() || isValid(msg.key()))) {

                    Set<String> equipped = readKeys(
                        player.getPersistentData()
                            .getString(DATA_KEY)
                    );

                    if (msg.key().isEmpty()) {
                        equipped.clear();
                    } else if (!equipped.add(msg.key())) {
                        equipped.remove(msg.key());
                    }

                    String updated = String.join(",", equipped);

                    player.getPersistentData().putString(
                        DATA_KEY,
                        updated
                    );

                    CHANNEL.send(
                        PacketDistributor.ALL.noArg(),
                        new AccessoryStateS2C(
                            player.getUUID(),
                            updated
                        )
                    );
                }

                context.setPacketHandled(true);
            })
            .add();

        CHANNEL.messageBuilder(
                AccessoryStateS2C.class,
                packetId++,
                NetworkDirection.PLAY_TO_CLIENT
            )
            .encoder((msg, buf) -> {
                buf.writeUUID(msg.playerId());
                buf.writeUtf(msg.key(), 256);
            })
            .decoder(buf ->
                new AccessoryStateS2C(
                    buf.readUUID(),
                    buf.readUtf(256)
                )
            )
            .consumerMainThread((msg, ctx) -> {
                NetworkEvent.Context context = ctx.get();

                ru.medievalaccessories.client.ClientAccessoryData.set(
                    msg.playerId(),
                    msg.key()
                );

                context.setPacketHandled(true);
            })
            .add();
    }

    private static boolean isValid(String key) {
        return VALID_KEYS.contains(key);
    }

    private static Set<String> readKeys(String stored) {
        Set<String> result = new LinkedHashSet<>();

        if (stored == null || stored.isBlank()) {
            return result;
        }

        for (String key : stored.split(",")) {
            if (isValid(key)) {
                result.add(key);
            }
        }

        return result;
    }

    public static void sendSelection(String key) {
        CHANNEL.sendToServer(
            new SetAccessoryC2S(key)
        );
    }

    public static void syncPlayer(
        ServerPlayer recipient,
        ServerPlayer subject
    ) {
        String keys = subject.getPersistentData()
            .getString(DATA_KEY);

        CHANNEL.send(
            PacketDistributor.PLAYER.with(() -> recipient),
            new AccessoryStateS2C(
                subject.getUUID(),
                keys
            )
        );
    }

    public record SetAccessoryC2S(String key) {}

    public record AccessoryStateS2C(
        UUID playerId,
        String key
    ) {}

    @Mod.EventBusSubscriber(
        modid = MedievalAccessories.MOD_ID
    )
    public static class ServerEvents {

        @SubscribeEvent
        public static void onLogin(
            PlayerEvent.PlayerLoggedInEvent event
        ) {
            if (!(event.getEntity() instanceof ServerPlayer joining)) {
                return;
            }

            for (ServerPlayer online :
                joining.server.getPlayerList().getPlayers()) {

                syncPlayer(joining, online);
            }

            String own = joining.getPersistentData()
                .getString(DATA_KEY);

            CHANNEL.send(
                PacketDistributor.ALL.noArg(),
                new AccessoryStateS2C(
                    joining.getUUID(),
                    own
                )
            );
        }
    }
}