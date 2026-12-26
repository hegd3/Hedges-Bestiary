package com.hedge.hedges_bestiary.client.renderer;

import com.hedge.hedges_bestiary.HedgesBestiary;
import com.hedge.hedges_bestiary.client.EntityLayers;
import com.hedge.hedges_bestiary.client.models.SnokoModel;
import com.hedge.hedges_bestiary.entity.living.SnokoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SnokoRenderer extends MobRenderer<SnokoEntity, SnokoModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/snoko.png");

    public SnokoRenderer(EntityRendererProvider.Context context) {
        super(context, new SnokoModel(context.bakeLayer(EntityLayers.SNOKO_LAYER)), 1.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(SnokoEntity snokoEntity) {
        return TEXTURE;
    }
}
