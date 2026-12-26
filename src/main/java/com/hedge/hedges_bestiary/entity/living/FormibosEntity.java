package com.hedge.hedges_bestiary.entity.living;

import com.hedge.hedges_bestiary.client.particle.ShockWaveParticleOptions;
import com.hedge.hedges_bestiary.entity.ai.goal.*;
import com.hedge.hedges_bestiary.entity.ai.goal.specific.FormibosAttackGoal;
import com.hedge.hedges_bestiary.entity.ai.navigation.HBPathNavigatorGround;
import com.hedge.hedges_bestiary.entity.ai.targeting.HBHurtByTargetGoal;
import com.hedge.hedges_bestiary.entity.ai.targeting.TargetMonstersGoal;
import com.hedge.hedges_bestiary.entity.ai.targeting.TargetPlayersGoal;
import com.hedge.hedges_bestiary.entity.types.AttackStateMob;
import com.hedge.hedges_bestiary.entity.types.HBTamableAnimal;
import com.hedge.hedges_bestiary.entity.util.AttackHelpers;
import com.hedge.hedges_bestiary.entity.util.EntityHelpers;
import com.hedge.hedges_bestiary.registry.HBEntities;
import com.hedge.hedges_bestiary.registry.HBParticles;
import com.hedge.hedges_bestiary.util.SmoothAnimationState;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class FormibosEntity extends HBTamableAnimal implements AttackStateMob {

    public final AnimationState biteAnimationState = new AnimationState();
    public final AnimationState headButtAnimationState = new AnimationState();
    public final AnimationState goadAnimationState = new AnimationState();
    public final AnimationState enrageAnimationState = new AnimationState();
    public final SmoothAnimationState chargeStartupAnimationState = new SmoothAnimationState(0.2f);
    public final SmoothAnimationState chargeAnimationState = new SmoothAnimationState(0.2f);

    public final SmoothAnimationState guardAnimationState = new SmoothAnimationState(0.2f);
    public final AnimationState headShakeAnimationState = new AnimationState();
    private static final EntityDataAccessor<Boolean> IS_ENRAGED = SynchedEntityData.defineId(FormibosEntity.class, EntityDataSerializers.BOOLEAN);

    private int goadCD = 0;
    private int enrageCD = 0;
    private int enragedTicks = 0;
    private int chargeCD = 0;
    public FormibosEntity(EntityType<? extends FormibosEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected PathNavigation createNavigation(Level pLevel) {
        return new HBPathNavigatorGround(this, pLevel);
    }

    public static AttributeSupplier.Builder bakeAttributes(){
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 130.0D)
                .add(Attributes.ARMOR, 18.0D)
                .add(Attributes.ATTACK_DAMAGE, 9.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 0.8D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9)
                .add(Attributes.FOLLOW_RANGE, 35F)
                .add(Attributes.MOVEMENT_SPEED, 0.22F)
                .add(Attributes.STEP_HEIGHT, 1.0F);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_ENRAGED, false);
    }

    @Override
    public boolean hurt(DamageSource source, float pAmount) {
        if (source.is(DamageTypeTags.IS_PROJECTILE)) {
            pAmount *= 0.5f;
        }
        return super.hurt(source, pAmount);
    }

    @Override
    public void handleDamageEvent(DamageSource damageSource) {
        if (this.getAnimState() == 4) {
            this.walkAnimation.setSpeed(1.5F);
            if (this.level().isClientSide) {
                this.createShockWaveParticle();
            } else if (this.enragedTicks > -100) {
                this.enragedTicks-= 10;
            }
        } else {
            super.handleDamageEvent(damageSource);
        }
    }



    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource damageSource) {
        if (this.getAnimState() == 4) {
            return SoundEvents.ANVIL_LAND;
        }
        return super.getHurtSound(damageSource);
    }

    @Override
    protected void registerGoals() {
        int i = 0;
        this.goalSelector.addGoal(i++, new FloatGoal(this));
        this.goalSelector.addGoal(i++, new MountOverrideGoal(this));
        this.goalSelector.addGoal(i++, new HBSitWhenOrderedGoal(this));
        this.goalSelector.addGoal(i++, new HBFollowOwnerGoal(this, 1.2D, 1.4D, 7.0f, 10.0f));
        this.goalSelector.addGoal(i++, new FormibosAttackGoal(this));
        this.goalSelector.addGoal(i++, new MoveToHomePosGoal(this));
        this.goalSelector.addGoal(i++, new WaterAvoidingRandomStrollGoal(this, 1));
        this.goalSelector.addGoal(i++, new LookAtPlayerGoal(this, LivingEntity.class, 8));
        this.goalSelector.addGoal(i++, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(i, new DancingGoal(this));

        this.targetSelector.addGoal(0, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(1, new HBHurtByTargetGoal(this, true, TamableAnimal.class));
        this.targetSelector.addGoal(2, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new TargetPlayersGoal(this));
        this.targetSelector.addGoal(4, new TargetMonstersGoal(this));

    }

    @Override
    public void tick() {
        super.tick();
        this.yBodyRot = Mth.approachDegrees(this.yBodyRotO, this.getAnimState() > 2 ? yHeadRotO : yBodyRot, 10);
        if (this.level().isClientSide()) {
            this.setUpAnimStates();
        } else {
            if (this.getTarget() == null && this.tickCount % 200 == 0) {
                this.heal(20);
            }
            if (this.goadCD > 0) {
                this.goadCD--;
            }
            if (this.chargeCD > 0) {
                this.chargeCD--;
            }
            if (this.isEnraged()) {
                if (this.enragedTicks < 300) {
                    this.enragedTicks++;
                } else {
                    this.setEnraged(false);
                    this.enragedTicks = 0;
                }
            } else if (this.enrageCD > 0) {
                this.enrageCD--;
            }
        }

        if (this.getAnimState() > 0 && this.isAlive()) {
            this.animTicks++;
            switch (this.getAnimState()) {
                case 1 -> {
                    if (!this.level().isClientSide()) {
                        if (this.animTicks == 11) {
                            List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, this.getLookAngle(), 2, 2, 2, 4);
                            if (this.isEnraged()) {
                                for (LivingEntity entity : hit) {
                                    AttackHelpers.betterHurt(this, entity, 1.2f);
                                }
                            } else {
                                for (LivingEntity entity : hit) {
                                    this.doHurtTarget(entity);
                                }
                            }

                        } else if (this.animTicks > 18) {
                            this.resetAnimState();
                        }
                    } else {
                        if (this.animTicks == 11) {
                            this.createSparkParticle();
                        }
                    }
                }
                case 2 -> {
                    if (this.animTicks == 8) {
                        this.addDeltaMovement(EntityHelpers.bodyAngle(this).scale(0.9f));
                    } else if (!this.level().isClientSide) {
                        if (this.animTicks == 10) {
                            List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, this.getLookAngle(), 2, 2, 2, 6);
                            if (!hit.isEmpty()) {
                                float dmg = this.isEnraged() ? 1.1f : 0.8f;
                                for (LivingEntity entity : hit) {
                                    if (AttackHelpers.betterHurt(this, entity, dmg, 1.5f)) {
                                        EntityHelpers.knockUp(entity, 0.5);
                                    }
                                }
                                this.level().broadcastEntityEvent(this, (byte)49);
                            }
                        } else if (this.animTicks > 20) {
                            this.resetAnimState();
                        }
                    }
                }
                case 3 -> {
                    if (this.level().isClientSide) {
                        switch (this.animTicks) {
                            case 7, 12 -> this.createSparkParticle();
                            case 10 -> this.createShockWaveParticle();

                        }
                    } else if (this.animTicks > 27) {
                        this.goadCD = 200;
                        this.resetAnimState();
                        if (!this.isEnraged()) {
                            this.enrageCD += 60;
                        }
                    } else if (this.animTicks == 10) {
                        List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, Vec3.ZERO, 4, 1, 4, 10);
                        if (!hit.isEmpty()) {
                            float dmg = this.isEnraged() ? 0.75f : 0.4f;
                            for (LivingEntity entity : hit) {
                                if (AttackHelpers.betterHurt(this, entity, dmg, 2f)) {
                                    EntityHelpers.knockUp(entity, 0.3);
                                }
                            }
                        }

                    }
                }
                case 4 -> {
                    if (!this.level().isClientSide && this.animTicks > 40) {
                        if (this.getTarget() != null) {
                            this.animTicks = 0;
                            this.setAnimState(5);
                            this.setEnraged(true);
                            this.enrageCD = 300;
                        } else {
                            this.resetAnimState();
                        }
                    }
                }
                case 5 -> {
                    if (this.level().isClientSide) {
                        switch (this.animTicks) {
                            case 7, 12, 20 -> this.createSparkParticle();
                            case 8, 21 -> this.createShockWaveParticle();
                        }
                    } else if (this.animTicks > 29) {
                        this.resetAnimState();
                    } else if (this.animTicks == 8 || this.animTicks == 21) {
                        List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, Vec3.ZERO, 4, 1, 4, 10);
                        if (!hit.isEmpty()) {
                            for (LivingEntity entity : hit) {
                                if (AttackHelpers.betterHurt(this, entity, 0.75f, 2f)) {
                                    EntityHelpers.knockUp(entity, 0.3);
                                }
                            }
                        }
                    }
                }
                case 6 -> {
                    if (!this.level().isClientSide && this.animTicks > 15) {
                        this.animTicks = 0;
                        this.setAnimState(7);
                    }
                }
                case 7 -> {
                    if (this.onGround()) {
                        this.setDeltaMovement(EntityHelpers.bodyAngle(this).scale(0.65f));
                    }
                    if (!this.level().isClientSide) {
                        if (this.animTicks > 40 || this.isInFluidType()) {
                            this.animTicks = 0;
                            if (this.isEnraged() && this.chargeCD == 0) {
                                this.setAnimState(6);
                            } else {
                                this.setAnimState(2);
                            }
                            this.chargeCD = 200;
                        } else if (this.animTicks % 5 == 0) {
                            this.level().broadcastEntityEvent(this, (byte)49);
                            List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, this.getLookAngle(), 3, 2, 3, 8);
                            float dmg = this.isEnraged() ? 0.6f : 0.4f;
                            for (LivingEntity entity : hit) {
                                if (AttackHelpers.betterHurt(this, entity, dmg, 1.2f)) {
                                    EntityHelpers.knockUp(entity, 0.25);
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    private void createSparkParticle() {
        Vec3 v = this.position().add(EntityHelpers.bodyAngle(this).scale(2).add(0, 0.5f, 0));
        this.level().addParticle(HBParticles.IMPACT_SPARK.get(), true, v.x, v.y, v.z, 0.0D, 0.0D, 0.0D);
    }

    private void createShockWaveParticle() {
        this.level().addParticle(new ShockWaveParticleOptions(-this.getYRot(), 3.5f, this.isEnraged() ? 0xFFB57D : 0xF2F527),
        true, this.getX(), this.getY() + 0.1, this.getZ(), 0.0D, 0.0D, 0.0D);

    }

    @Override
    public void travel(Vec3 travelVector) {
        if (this.getAnimState() == 3 || this.getAnimState() == 5) {
            super.travel(Vec3.ZERO);
        } else {
            if (this.getAnimState() == 4) {
                this.setSpeed((float)this.getAttributes().getValue(Attributes.MOVEMENT_SPEED) / 2);
            }
            super.travel(travelVector);
        }
    }

    @Override
    public void setUpAnimStates() {
        super.setUpAnimStates();
        int animState = this.getAnimState();
        this.biteAnimationState.animateWhen(animState == 1, this.tickCount);
        this.headButtAnimationState.animateWhen(animState == 2, this.tickCount);
        this.goadAnimationState.animateWhen(animState == 3, this.tickCount);
        this.guardAnimationState.animateWhen(animState == 4, this.tickCount);
        this.enrageAnimationState.animateWhen(animState == 5, this.tickCount);
        this.chargeStartupAnimationState.animateWhen(animState == 6, this.tickCount);
        this.chargeAnimationState.animateWhen(animState == 7, this.tickCount);
        this.headShakeAnimationState.animateWhen(animState == 8, this.tickCount);
    }

    @Override
    public boolean isPushable() {
        return this.getAnimState() < 4 && super.isPushable();
    }

    @Override
    protected boolean canOwnerMount(Player player) {
        return !this.isBaby();
    }

    @Override
    protected boolean canOwnerCommand(Player player) {
        return player.isShiftKeyDown();
    }

    @Override
    public void playIdle() {

    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return HBEntities.FORMIBOS.get().create(serverLevel);
    }

    @Override
    public SleepType getSleepType() {
        return SleepType.RESTLESS;
    }

    @Override
    public void setAttacking() {
        this.setAnimState(this.getRandom().nextBoolean() ? 1 : 2);
    }

    @Override
    public boolean canUseAttack(LivingEntity entity, double attackReach, double dist) {
        return attackReach >= dist;
    }

    public boolean canGoad(double attackReach, double dist) {
        return this.goadCD == 0 && attackReach * 10 >= dist;
    }

    public boolean canCharge(double attackReach, double dist) {
        return this.chargeCD == 0 && attackReach * 8 >= dist;
    }

    public boolean canGuard(double attackReach, double dist) {
        return this.enrageCD == 0 && attackReach * 5 >= dist;
    }

    @Override
    public double getAttackReachSqr(LivingEntity entity) {
        return this.getBbWidth() * this.getBbWidth() * 2.7 + entity.getBbWidth();
    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return false;
    }

    public boolean isEnraged() {
        return this.entityData.get(IS_ENRAGED);
    }

    public void setEnraged(boolean b) {
        this.entityData.set(IS_ENRAGED, b);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 49) {
            Vec3 v = this.position().add(EntityHelpers.bodyAngle(this).scale(3.5f).add(0, 1.25f, 0));
            this.level().addParticle(HBParticles.BIG_IMPACT_SPARK.get(), true, v.x, v.y, v.z, 0.0D, 0.0D, 0.0D);
        }
        super.handleEntityEvent(id);
    }
}
