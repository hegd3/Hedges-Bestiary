package com.hedge.hedges_bestiary.client.renderer;

import com.hedge.hedges_bestiary.HedgesBestiary;
import com.hedge.hedges_bestiary.client.EntityLayers;
import com.hedge.hedges_bestiary.client.models.FormibosModel;
import com.hedge.hedges_bestiary.entity.living.FormibosEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FormibosRenderer extends MobRenderer<FormibosEntity, FormibosModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/formibos.png");

    public FormibosRenderer(EntityRendererProvider.Context context) {
        super(context, new FormibosModel(context.bakeLayer(EntityLayers.FORMIBOS_LAYER)), 2.7f);
    }

    @Override
    public ResourceLocation getTextureLocation(FormibosEntity formibosEntity) {
        return TEXTURE;
    }
}
