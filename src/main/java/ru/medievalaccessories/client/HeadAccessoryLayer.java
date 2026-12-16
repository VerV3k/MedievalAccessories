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
        String selected = ClientAccessoryData.get(player.getUUID());
        int index = -1;
        for (int i = 0; i < KEYS.length; i++) {
            if (KEYS[i].equals(selected)) { index = i; break; }
        }
        if (index < 0) return;

        poseStack.pushPose();
        this.getParentModel().getHead().translateAndRotate(poseStack);
        // Config value is expressed in model pixels; PoseStack uses block units.
        poseStack.translate(0.0D, AccessoryClientConfig.getHeightOffset() / 16.0D, 0.0D);
        ResourceLocation texture=new ResourceLocation(MedievalAccessories.MOD_ID,"textures/entity/"+KEYS[index]+".png");
        models[index].render(poseStack,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),packedLight,OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }

}
