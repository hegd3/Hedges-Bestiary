package com.hedge.hedges_bestiary.client.renderer;

import com.hedge.hedges_bestiary.HedgesBestiary;
import com.hedge.hedges_bestiary.client.EntityLayers;
import com.hedge.hedges_bestiary.client.models.GrumbleGullModel;
import com.hedge.hedges_bestiary.entity.living.GrumbleGullEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GrumbleGullRenderer extends MobRenderer<GrumbleGullEntity, GrumbleGullModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/grumble_gull/grumble_gull.png");
    private static final ResourceLocation SLEEP = ResourceLocation.fromNamespaceAndPath(HedgesBestiary.MODID, "textures/entity/grumble_gull/grumble_gull_sleep.png");

    public GrumbleGullRenderer(EntityRendererProvider.Context context) {
        super(context, new GrumbleGullModel(context.bakeLayer(EntityLayers.GRUMBLE_GULL_LAYER)), 1);
    }

    @Override
    public ResourceLocation getTextureLocation(GrumbleGullEntity entity) {
        return entity.isNapping() ? SLEEP : TEXTURE;
    }
}
