
package ru.medievalaccessories.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.texture.OverlayTexture;

import ru.medievalaccessories.MedievalAccessories;

public class HeadAccessoryLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private static final String[] KEYS = {
        "elf_ears",
        "demon_horns",
        "crown",
        "royal_circlet",
        "laurel_wreath",
        "wizard_hat",
        "headband",
        "deer_antlers"
    };

    private final ModelPart[] models = new ModelPart[KEYS.length];

    public HeadAccessoryLayer(
        RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent
    ) {
        super(parent);

        for (int i = 0; i < KEYS.length; i++) {
            models[i] = AccessoryModels.bake(KEYS[i]);
        }
    }

    @Override
    public void render(
        PoseStack poseStack,
        MultiBufferSource buffers,
        int packedLight,
        AbstractClientPlayer player,
        float limbSwing,
        float limbSwingAmount,
        float partialTick,
        float ageInTicks,
        float netHeadYaw,
        float headPitch
    ) {
        String selected = ClientAccessoryData.get(player.getUUID());

        if (selected == null || selected.isBlank()) {
            return;
        }

        String[] equipped = selected.split(",");

        poseStack.pushPose();

        this.getParentModel().getHead().translateAndRotate(poseStack);

        poseStack.translate(
            0.0D,
            AccessoryClientConfig.getHeightOffset() / 16.0D,
            0.0D
        );

        for (int i = 0; i < KEYS.length; i++) {

            boolean equippedAccessory = false;

            for (String key : equipped) {
                if (KEYS[i].equals(key.trim())) {
                    equippedAccessory = true;
                    break;
                }
            }

            if (!equippedAccessory) {
                continue;
            }

            ResourceLocation texture = new ResourceLocation(
                MedievalAccessories.MOD_ID,
                "textures/entity/" + KEYS[i] + ".png"
            );

            models[i].render(
                poseStack,
                buffers.getBuffer(
                    RenderType.entityCutoutNoCull(texture)
                ),
                packedLight,
                OverlayTexture.NO_OVERLAY
            );
        }

        poseStack.popPose();
    }
}