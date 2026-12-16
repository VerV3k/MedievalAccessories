package ru.medievalaccessories.client;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.client.renderer.texture.OverlayTexture;
import ru.medievalaccessories.MedievalAccessories;

public class HeadAccessoryLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final String[] KEYS = {"elf_ears","demon_horns","crown","royal_circlet","laurel_wreath","wizard_hat","headband","deer_antlers"};
    private final ModelPart[] models = new ModelPart[KEYS.length];

    public HeadAccessoryLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
        for (int i=0;i<KEYS.length;i++) models[i]=AccessoryModels.bake(KEYS[i]);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffers, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        ItemStack helmet=player.getItemBySlot(EquipmentSlot.HEAD);
        if (helmet.isEmpty() || !(helmet.getItem() instanceof ArmorItem armor) ||
            armor.getEquipmentSlot()!=EquipmentSlot.HEAD) return;
        int index=accessoryIndex(helmet.getHoverName().getString().trim());
        if (index<0) return;

        poseStack.pushPose();
        this.getParentModel().getHead().translateAndRotate(poseStack);
        ResourceLocation texture=new ResourceLocation(MedievalAccessories.MOD_ID,"textures/entity/"+KEYS[index]+".png");
        models[index].render(poseStack,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),packedLight,OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }

    private static int accessoryIndex(String name) {
        return switch(name.toLowerCase(java.util.Locale.ROOT)) {
            case "elf ears" -> 0;
            case "demon horns" -> 1;
            case "crown" -> 2;
            case "royal circlet" -> 3;
            case "laurel wreath" -> 4;
            case "wizard hat" -> 5;
            case "headband" -> 6;
            case "deer antlers" -> 7;
            default -> -1;
        };
    }
}
