package com.hedge.hedges_bestiary.client.renderer;

import com.hedge.hedges_bestiary.HedgesBestiary;
import com.hedge.hedges_bestiary.client.EntityLayers;
import com.hedge.hedges_bestiary.client.models.FormibosModel;
import com.hedge.hedges_bestiary.entity.living.FormibosEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class FormibosRenderer extends MobRenderer<FormibosEntity, FormibosModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/formibos/formibos.png");
    private static final ResourceLocation ENRAGED = ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/formibos/formibos_enraged.png");
    private static final RenderType EYES = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/formibos/formibos_eyes.png"));
    private static final RenderType EYES_ENRAGED = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/formibos/formibos_enraged_eyes.png"));

    public FormibosRenderer(EntityRendererProvider.Context context) {
        super(context, new FormibosModel(context.bakeLayer(EntityLayers.FORMIBOS_LAYER)), 2.3f);
        this.addLayer(new FormibosEyesLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(FormibosEntity entity) {
        return entity.isEnraged() ? ENRAGED : TEXTURE;
    }

    static class FormibosEyesLayer extends EyesLayer<FormibosEntity, FormibosModel> {

        public FormibosEyesLayer(RenderLayerParent<FormibosEntity, FormibosModel> renderer) {
            super(renderer);
        }
        @Override
        public void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, FormibosEntity entity, float pLimbSwing, float pLimbSwingAmount, float pPartialTicks, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
            if (!entity.isInvisible()) {
                VertexConsumer vertexconsumer = pBuffer.getBuffer(entity.isEnraged() ? EYES_ENRAGED: EYES);
                this.getParentModel().renderToBuffer(pPoseStack, vertexconsumer, 15728640, OverlayTexture.NO_OVERLAY);
            }
        }
        @Override
        public RenderType renderType() {
            return EYES;
        }
    }
}

