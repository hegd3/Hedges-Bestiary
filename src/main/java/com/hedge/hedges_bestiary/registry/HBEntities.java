package com.hedge.hedges_bestiary.registry;

import com.hedge.hedges_bestiary.HedgesBestiary;
import com.hedge.hedges_bestiary.entity.living.*;
import com.hedge.hedges_bestiary.entity.living.ambientfish.GildGliderEntity;
import com.hedge.hedges_bestiary.entity.living.ambientfish.ChubEntity;
import com.hedge.hedges_bestiary.entity.living.ambientfish.SkibEntity;
import com.hedge.hedges_bestiary.entity.projectile.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class HBEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, HedgesBestiary.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<BurodonEntity>> BURODON =
            ENTITY_TYPES.register("burodon", () -> EntityType.Builder.of(BurodonEntity::new, MobCategory.CREATURE)
                    .sized(1.4f, 1.8f).build("burodon"));

    public static final DeferredHolder<EntityType<?>, EntityType<SpottedStrikerEntity>> SPOTTED_STRIKER =
            ENTITY_TYPES.register("spotted_striker", () -> EntityType.Builder.of(SpottedStrikerEntity::new, MobCategory.WATER_CREATURE)
                    .sized(1.6f, 1.37f).build("spotted_striker"));

    public static final DeferredHolder<EntityType<?>, EntityType<PlomboEntity>> PLOMBO =
            ENTITY_TYPES.register("plombo", () -> EntityType.Builder.of(PlomboEntity::new, MobCategory.CREATURE)
                    .sized(1.8f, 2.2f).build("plombo"));

    public static final DeferredHolder<EntityType<?>, EntityType<GurkEntity>> GURK =
            ENTITY_TYPES.register("gurk", () -> EntityType.Builder.of(GurkEntity::new, MobCategory.WATER_CREATURE)
                    .sized(1.0f, 0.7f).build("gurk"));

    public static final DeferredHolder<EntityType<?>, EntityType<MurkEntity>> MURK =
            ENTITY_TYPES.register("murk", () -> EntityType.Builder.of(MurkEntity::new, MobCategory.WATER_CREATURE)
                    .sized(2.45f, 2.18f).setTrackingRange(9).fireImmune().build("murk"));

    public static final DeferredHolder<EntityType<?>, EntityType<MurkSmoke>> MURK_SMOKE =
            ENTITY_TYPES.register("murk_smoke", () -> EntityType.Builder.of(MurkSmoke::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).build("murk_smoke"));

    public static final DeferredHolder<EntityType<?>, EntityType<TearacudaEntity>> TEARACUDA =
            ENTITY_TYPES.register("tearacuda", () -> EntityType.Builder.of(TearacudaEntity::new, MobCategory.WATER_CREATURE)
                    .sized(1.3f, 1f).build("tearacuda"));

    public static final DeferredHolder<EntityType<?>, EntityType<ZappetEntity>> ZAPPET =
            ENTITY_TYPES.register("zappet", () -> EntityType.Builder.of(ZappetEntity::new, MobCategory.CREATURE)
                    .sized(0.8f, 1.3f).fireImmune().build("zappet"));

    public static final DeferredHolder<EntityType<?>, EntityType<GildGliderEntity>> GILD_GLIDER =
            ENTITY_TYPES.register("gild_glider", () -> EntityType.Builder.of(GildGliderEntity::new, MobCategory.WATER_AMBIENT)
                    .sized(0.8f, 0.25f).build("gild_glider"));

    public static final DeferredHolder<EntityType<?>, EntityType<ChubEntity>> CHUB =
            ENTITY_TYPES.register("chub", () -> EntityType.Builder.of(ChubEntity::new, MobCategory.WATER_AMBIENT)
                    .sized(0.8f, 0.57f).build("chub"));

    public static final DeferredHolder<EntityType<?>, EntityType<FerocetusEntity>> FEROCETUS =
            ENTITY_TYPES.register("ferocetus", () -> EntityType.Builder.of(FerocetusEntity::new, MobCategory.WATER_CREATURE)
                    .sized(2.7f, 2.1f).setTrackingRange(9).build("ferocetus"));

    public static final DeferredHolder<EntityType<?>, EntityType<EndgelEntity>> ENDGEL =
            ENTITY_TYPES.register("endgel", () -> EntityType.Builder.of(EndgelEntity::new, MobCategory.MONSTER)
                    .sized(2.8f, 2.4f).setTrackingRange(11).fireImmune().build("endgel"));

    public static final DeferredHolder<EntityType<?>, EntityType<EndgelBullet>> ENDGEL_BULLET =
            ENTITY_TYPES.register("endgel_bullet", () -> EntityType.Builder.of(EndgelBullet::new, MobCategory.MISC)
                    .sized(0.8f, 0.8f).fireImmune().build("endgel_bullet"));

    public static final DeferredHolder<EntityType<?>, EntityType<EndgelBlast>> ENDGEL_BLAST =
            ENTITY_TYPES.register("endgel_blast", () -> EntityType.Builder.of(EndgelBlast::new, MobCategory.MISC)
                    .sized(1.5f, 1.5f).fireImmune().build("endgel_blast"));

    public static final DeferredHolder<EntityType<?>, EntityType<DawnDoveEntity>> DAWN_DOVE =
            ENTITY_TYPES.register("dawn_dove", () -> EntityType.Builder.of(DawnDoveEntity::new, MobCategory.CREATURE)
                    .sized(2.8f, 2.8f).setTrackingRange(11).fireImmune().build("dawn_dove"));

    public static final DeferredHolder<EntityType<?>, EntityType<DragonFireBall>> DRAGON_FIREBALL =
            ENTITY_TYPES.register("dragon_fireball", () -> EntityType.Builder.of(DragonFireBall::new, MobCategory.MISC)
                    .sized(1f, 1f).fireImmune().build("dragon_fireball"));

    public static final DeferredHolder<EntityType<?>, EntityType<SkibEntity>> SKIB =
            ENTITY_TYPES.register("skib", () -> EntityType.Builder.of(SkibEntity::new, MobCategory.WATER_AMBIENT)
                    .sized(0.68f, 0.47f).build("skib"));

    public static final DeferredHolder<EntityType<?>, EntityType<BlurpumEntity>> BLURPUM =
            ENTITY_TYPES.register("blurpum", () -> EntityType.Builder.of(BlurpumEntity::new, MobCategory.WATER_CREATURE)
                    .sized(1.4f, 1.35f).build("blurpum"));

    public static final DeferredHolder<EntityType<?>, EntityType<GawkEntity>> GAWK =
            ENTITY_TYPES.register("gawk", () -> EntityType.Builder.of(GawkEntity::new, MobCategory.CREATURE)
                    .sized(1.1f, 1.2f).build("gawk"));

    public static final DeferredHolder<EntityType<?>, EntityType<GophEntity>> GOPH =
            ENTITY_TYPES.register("goph", () -> EntityType.Builder.of(GophEntity::new, MobCategory.CREATURE)
                    .sized(0.8f, 0.8f).build("goph"));

    public static final DeferredHolder<EntityType<?>, EntityType<ZippermouthEntity>> ZIPPERMOUTH =
            ENTITY_TYPES.register("zippermouth", () -> EntityType.Builder.of(ZippermouthEntity::new, MobCategory.WATER_CREATURE)
                    .sized(2.2f, 1.8f).setTrackingRange(12).build("zippermouth"));

    public static final DeferredHolder<EntityType<?>, EntityType<ZipperlingEntity>> ZIPPERLING =
            ENTITY_TYPES.register("zipperling", () -> EntityType.Builder.of(ZipperlingEntity::new, MobCategory.WATER_CREATURE)
                    .sized(1.3f, 0.8f).build("zipperling"));

    public static final DeferredHolder<EntityType<?>, EntityType<NibNibEntity>> NIB_NIB =
            ENTITY_TYPES.register("nib_nib", () -> EntityType.Builder.of(NibNibEntity::new, MobCategory.WATER_CREATURE)
                    .sized(0.8f, 0.8f).build("nib_nib"));

    public static final DeferredHolder<EntityType<?>, EntityType<GrumbleGullEntity>> GRUMBLE_GULL =
            ENTITY_TYPES.register("grumble_gull", () -> EntityType.Builder.of(GrumbleGullEntity::new, MobCategory.CREATURE)
                    .sized(2.5f, 2.5f).setTrackingRange(11).build("grumble_gull"));

    public static final DeferredHolder<EntityType<?>, EntityType<FormibosEntity>> FORMIBOS =
            ENTITY_TYPES.register("formibos", () -> EntityType.Builder.of(FormibosEntity::new, MobCategory.CREATURE)
                    .sized(2.45f, 2.94f).setTrackingRange(9).build("formibos"));

    public static final DeferredHolder<EntityType<?>, EntityType<SnokoEntity>> SNOKO =
            ENTITY_TYPES.register("snoko", () -> EntityType.Builder.of(SnokoEntity::new, MobCategory.CREATURE)
                    .sized(2.25f, 1.32f).setTrackingRange(9).build("snoko"));

    public static void register(IEventBus eventbus) {
        ENTITY_TYPES.register(eventbus);
    }

}
