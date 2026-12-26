package com.hedge.hedges_bestiary.entity.living;

import com.hedge.hedges_bestiary.entity.ai.control.SemiaquaticMoveControl;
import com.hedge.hedges_bestiary.entity.ai.goal.*;
import com.hedge.hedges_bestiary.entity.ai.goal.specific.SnokoAttackGoal;
import com.hedge.hedges_bestiary.entity.ai.navigation.HBAmphibiousPathNavigator;
import com.hedge.hedges_bestiary.entity.ai.targeting.HBHurtByTargetGoal;
import com.hedge.hedges_bestiary.entity.ai.targeting.TargetMonstersGoal;
import com.hedge.hedges_bestiary.entity.ai.targeting.TargetPlayersGoal;
import com.hedge.hedges_bestiary.entity.types.AttackStateMob;
import com.hedge.hedges_bestiary.entity.types.HBTamableAnimal;
import com.hedge.hedges_bestiary.entity.util.AttackHelpers;
import com.hedge.hedges_bestiary.entity.util.EntityHelpers;
import com.hedge.hedges_bestiary.entity.util.SegmentHelper;
import com.hedge.hedges_bestiary.util.SmoothAnimationState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SnokoEntity extends HBTamableAnimal implements AttackStateMob {
    private int buryCD = 0;
    public float prevPitch = 0.0F;
    public float pitch = 0.0F;
    public final AnimationState biteAnimationState = new AnimationState();
    public final SmoothAnimationState tongueFlickAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState airAnimationState = new SmoothAnimationState(0.2f);
    public final SmoothAnimationState buriedAnimationState = new SmoothAnimationState(0.1f);
    public final SegmentHelper segmentHelper = new SegmentHelper(6,0.17F);


    public SnokoEntity(EntityType<? extends SnokoEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.moveControl = new SemiaquaticMoveControl(this, 999, 8, 0.25f);
        this.setPathfindingMalus(PathType.WATER, 0.0f);
        this.setPathfindingMalus(PathType.WATER_BORDER, 0.0f);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new HBAmphibiousPathNavigator(this, level);
    }

    @Override
    public boolean hurt(DamageSource source, float pAmount) {
        if (this.getAnimState() == 4) {
            pAmount *= 0.5f;
        }
        return super.hurt(source, pAmount);
    }

    @Override
    public void tick() {
        super.tick();
        this.yBodyRot = Mth.approachDegrees(this.yBodyRotO, yBodyRot, 10);
        this.tickPitch();
        if (this.level().isClientSide) {
            this.setUpAnimStates();
        } else {
            if (this.buryCD > 0) {
                this.buryCD--;
            }
        }
        this.segmentHelper.reactiveTick((this.yBodyRotO - this.yBodyRot) * 0.5F, this.prevPitch - this.pitch, (float)this.getDeltaMovement().horizontalDistance(), this.position(),
                this.level(), this.isInFluidType() || !this.onGround(), this.yBodyRot);
        if (this.getAnimState() > 0 && this.isAlive()) {
            if (this.getAnimState() != 4) {
                animTicks++;
            }
            switch(this.getAnimState()) {
                case 1 -> {
                     if (!this.level().isClientSide && this.animTicks > 18) {
                        this.resetAnimState();
                    }
                }
                case 2 -> {
                    if (this.animTicks == 12) {
                        this.addDeltaMovement(this.getLookAngle().scale(0.75f));
                    }
                    else if (this.animTicks == 18) {
                        if (!this.level().isClientSide) {
                            List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, this.getLookAngle(), 2, 2, 2, 6);
                            for (LivingEntity entity : hit) {
                                this.doHurtTarget(entity);
                            }
                        }
                    } else if (!this.level().isClientSide && this.animTicks > 23) {
                        this.resetAnimState();
                    }
                }
                case 3 -> {
                    if (this.animTicks > 10 && (this.onGround() || this.isInFluidType())) {
                        if (!this.level().isClientSide) {
                            List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, Vec3.ZERO, 3, 2, 3, 8);
                            for (LivingEntity entity : hit) {
                                this.doHurtTarget(entity);
                            }
                            this.resetAnimState();
                        }
                    }
                }
                case 4 -> {
                    if (this.onGround()) {
                        this.setDeltaMovement(EntityHelpers.bodyAngle(this).scale(0.3f));
                    }
                    if (!this.level().isClientSide) {
                        if (this.isInFluidType() || this.getTarget() == null) {
                            this.resetAnimState();
                            this.buryCD = 150;
                        }
                    } else {
                        float radius = this.getBbWidth() * 0.75F;
                        float particleCount = (2 + random.nextInt(2)) * radius;
                        for (int i1 = 0; i1 < particleCount; i1++) {
                            double motionX = (getRandom().nextFloat() - 0.5F) * 0.7D;
                            double motionY = getRandom().nextFloat() * 0.7D + 0.8F;
                            double motionZ = (getRandom().nextFloat() - 0.5F) * 0.7D;
                            float angle = (0.01745329251F * (this.yBodyRot + (i1 / particleCount) * 360F));
                            double extraX = radius * Mth.sin((float) (Math.PI + angle));
                            double extraZ = radius * Mth.cos(angle);
                            BlockState groundState = this.level().getBlockState(this.blockPosition().below());
                            if (groundState.isSolid()) {
                                level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, groundState), true, this.getX() + extraX, this.getY(), this.getZ() + extraZ, motionX, motionY, motionZ);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean canBeCollidedWith() {
        return this.getAnimState() < 3 && super.canBeCollidedWith();
    }

    private void tickPitch() {
        this.prevPitch = this.pitch;
        float target = this.onGround() ? 0 : (Mth.clamp((float)this.getDeltaMovement().y * 2F, -1.5F, 1.5F)) * -Mth.RAD_TO_DEG;
        this.pitch = Mth.approachDegrees(pitch, target, 4F);

    }

    public float getPitch(float partialTick) {
        return (this.prevPitch + (this.pitch - this.prevPitch) * partialTick);
    }

    @Override
    public boolean canFreeze() {
        return false;
    }

    public static AttributeSupplier.Builder bakeAttributes(){
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 80.0D)
                .add(Attributes.ARMOR, 6.0D)
                .add(Attributes.ATTACK_DAMAGE, 12.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 1D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75)
                .add(Attributes.FOLLOW_RANGE, 35F)
                .add(Attributes.MOVEMENT_SPEED, 0.22F)
                .add(Attributes.STEP_HEIGHT, 1.0F);
    }

    @Override
    protected int calculateFallDamage(float fallDistance, float damageMultiplier) {
        return 0;
    }

    @Override
    public void setUpAnimStates() {
        super.setUpAnimStates();
        int animState = this.getAnimState();
        this.tongueFlickAnimationState.animateWhen(animState == 1, this.tickCount);
        this.biteAnimationState.animateWhen(animState == 2, this.tickCount);
        this.airAnimationState.animateWhen(animState == 3, this.tickCount);
        this.buriedAnimationState.animateWhen(animState == 4, this.tickCount);

    }

    @Override
    protected void registerGoals() {
        int i = 0;
        this.goalSelector.addGoal(i++, new MountOverrideGoal(this));
        this.goalSelector.addGoal(i++, new HBSitWhenOrderedGoal(this, false));
        this.goalSelector.addGoal(i++, new HBFollowOwnerGoal(this, 1.2D, 1.4D, 7.0f, 10.0f));
        this.goalSelector.addGoal(i++, new SnokoAttackGoal(this));
        this.goalSelector.addGoal(i++, new MoveToHomePosGoal(this));
        this.goalSelector.addGoal(i++, new CustomSwimGoal(this, 1.0, 40, 15, 4, true, true));
        this.goalSelector.addGoal(i++, new SemiaquaticStrollGoal(this, 1.0));
        this.goalSelector.addGoal(i++, new IdleAnimationGoal<>(this, 40));
        this.goalSelector.addGoal(i, new DancingGoal(this));


        this.targetSelector.addGoal(0, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(1, new HBHurtByTargetGoal(this, true, TamableAnimal.class));
        this.targetSelector.addGoal(2, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new TargetPlayersGoal(this));
        this.targetSelector.addGoal(4, new TargetMonstersGoal(this));

    }

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    @Override
    public void travel(Vec3 pTravelVector) {
        if (this.isEffectiveAi() && this.isInWaterOrBubble()) {
            this.moveRelative(this.getSpeed(), pTravelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if (this.horizontalCollision && this.level().getBlockState(this.blockPosition().above()).isAir()) {
                final float f1 = this.getYRot() * Mth.DEG_TO_RAD;
                this.setDeltaMovement(this.getDeltaMovement().add(-Mth.sin(f1) * 0.08f, 0.04D, Mth.cos(f1) * 0.08f));
            }
        } else {
            super.travel(pTravelVector);
        }
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
    }

    @Override
    protected boolean canOwnerMount(Player player) {
        return false;
    }

    @Override
    protected boolean canOwnerCommand(Player player) {
        return player.isShiftKeyDown();
    }

    @Override
    public void playIdle() {
        this.setAnimState(1);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return false;
    }

    @Override
    public void setAttacking() {
        this.setAnimState(2);
    }

    @Override
    public boolean canUseAttack(LivingEntity entity, double attackReach, double dist) {
        return attackReach >= dist;
    }

    public boolean canBury(double attackReach, double dist) {
        return this.buryCD == 0 && attackReach * 20 >= dist && attackReach * 4 < dist && this.onGround();
    }

    public boolean canJump(double attackReach, double dist) {
        return attackReach * 0.75f >= dist;
    }

    @Override
    public double getAttackReachSqr(LivingEntity entity) {
        return this.getBbWidth() * this.getBbWidth() * 3 + entity.getBbWidth();
    }
}
