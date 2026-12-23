package com.hedge.hedges_bestiary.entity.living;

import com.hedge.hedges_bestiary.entity.ai.control.FlyingMoveControl;
import com.hedge.hedges_bestiary.entity.ai.control.SemiaquaticMoveControl;
import com.hedge.hedges_bestiary.entity.ai.goal.*;
import com.hedge.hedges_bestiary.entity.ai.navigation.HBAmphibiousPathNavigator;
import com.hedge.hedges_bestiary.entity.ai.navigation.HBFlightNavigator;
import com.hedge.hedges_bestiary.entity.ai.targeting.HBHurtByTargetGoal;
import com.hedge.hedges_bestiary.entity.ai.targeting.TargetMonstersGoal;
import com.hedge.hedges_bestiary.entity.ai.targeting.TargetPlayersGoal;
import com.hedge.hedges_bestiary.entity.ai.targeting.TargetWhenAwakeGoal;
import com.hedge.hedges_bestiary.entity.types.AttackStateMob;
import com.hedge.hedges_bestiary.entity.types.EggLayer;
import com.hedge.hedges_bestiary.entity.types.TamableFlyer;
import com.hedge.hedges_bestiary.entity.util.AttackHelpers;
import com.hedge.hedges_bestiary.util.SmoothAnimationState;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;

public class GrumbleGullEntity extends TamableFlyer implements EggLayer, AttackStateMob {

    public final SmoothAnimationState glideAnimationState = new SmoothAnimationState(0.1f);
    public final SmoothAnimationState flyUpAnimationState = new SmoothAnimationState(0.1f);
    public final SmoothAnimationState flyForwardAnimationState = new SmoothAnimationState(0.1f);
    public final SmoothAnimationState swimIdleAnimationState = new SmoothAnimationState(0.1f);
    public final SmoothAnimationState skimAnimationState = new SmoothAnimationState(0.1f);
    public final AnimationState biteAnimationState = new AnimationState();
    private float prevTrail;
    private float trail = 0.0f;

    public GrumbleGullEntity(EntityType<? extends GrumbleGullEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.moveControl = new SemiaquaticMoveControl(this, 999, 7, 3.0f);
        this.setPathfindingMalus(PathType.WATER, 0.0f);
        this.setPathfindingMalus(PathType.WATER_BORDER, 0.0f);

    }

    public static AttributeSupplier.Builder bakeAttributes(){
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.ATTACK_DAMAGE, 7.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 0.2D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.FOLLOW_RANGE, 35F)
                .add(Attributes.MOVEMENT_SPEED, 0.2F);
    }

    @Override
    protected void registerGoals() {
        int i = 0;
        this.goalSelector.addGoal(i++, new MountOverrideGoal(this));
        this.goalSelector.addGoal(i++, new HBSitWhenOrderedGoal(this, false));
        this.goalSelector.addGoal(i++, new EggLayerBreedGoal<>(this, 1.0f));
        this.goalSelector.addGoal(i++, new LayEggsGoal<>(this, 100, 1.0f));
        this.goalSelector.addGoal(i++, new GenericMeleeGoal<>(this, 1.3f));
        this.goalSelector.addGoal(i++, new FlyerFollowOwnerGoal(this, 1.2D, 1.3D, 8.0f, 8.0f));
        this.goalSelector.addGoal(i++, new FlyerMoveToHomePosGoal(this, 1.0D, 32, 2d));
        this.goalSelector.addGoal(i++, new NapGoal(this, false));
        this.goalSelector.addGoal(i++, new RandomlySitGoal(this));
        this.goalSelector.addGoal(i++, new SkimGoal());
        this.goalSelector.addGoal(i++, new CustomSwimGoal(this, 1.0f, 10, 10, 3, true, true));
        this.goalSelector.addGoal(i++, new SemiFlyerFlyingGoal<>(this, 1.0f, 60, 12, 60, 400));
        this.goalSelector.addGoal(i++, new SemiaquaticStrollGoal(this, 1.0f));
        this.goalSelector.addGoal(i++, new LookAtPlayerGoal(this, LivingEntity.class, 10));
        this.goalSelector.addGoal(i++, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(i, new DancingGoal(this));

        this.targetSelector.addGoal(0, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(1, new HBHurtByTargetGoal(this, true, TamableAnimal.class));
        this.targetSelector.addGoal(2, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new TargetPlayersGoal(this));
        this.targetSelector.addGoal(4, new TargetMonstersGoal(this));
        this.targetSelector.addGoal(5, new TargetWhenAwakeGoal<>(this, Player.class, null));
    }

    @Override
    public void tick() {
        super.tick();
        this.yBodyRot = Mth.approachDegrees(this.yBodyRotO, yBodyRot, 10);
        if (this.level().isClientSide()) {
            this.setUpAnimStates();
            this.tickTrailYaw();

        }
        if (!this.level().isClientSide) {
            if (this.getAnimState() > 0) {
                this.animTicks++;
                switch (this.getAnimState()) {
                    case 2 -> {
                        if (this.animTicks == 11) {
                            List<LivingEntity> hit = AttackHelpers.zoneHitbox(this, this.getLookAngle().scale(1.25), 2, 2, 2, 2);
                            for (LivingEntity e : hit) {
                                this.doHurtTarget(e);
                            }
                        } else if (this.animTicks > 19) {
                            this.resetAnimState();
                        }
                    }
                }
            }
        }
    }

    private void tickTrailYaw() {
        this.prevTrail = this.trail;
        this.trail = Mth.rotLerp(0.2F, this.trail, yBodyRotO - yBodyRot) * 0.8F;
    }

    public float getTrailYaw(float partialTick) {
        return (this.prevTrail + (this.trail - this.prevTrail) * partialTick);
    }



    @Override
    public void setUpAnimStates() {
        boolean flying = this.isFlying();
        Vec3 delta = this.getDeltaMovement();
        this.idleAnimationState.animateWhen(!flying, this.tickCount);
        this.swimIdleAnimationState.animateWhen(!flying && this.isInWater(), this.tickCount);
        this.sitAnimationState.animateWhen(this.isSitting() && !this.isDancing(), this.tickCount);
        this.danceAnimationState.animateWhen(this.isDancing(), this.tickCount);
        this.napAnimationState.animateWhen(this.isNapping(), this.tickCount);
        this.flyUpAnimationState.animateWhen(flying && (delta.y >= 0 || delta.horizontalDistanceSqr() < 0.002 || this.getAnimState() == 3), this.tickCount);
        this.flyForwardAnimationState.animateWhen(flying && delta.horizontalDistanceSqr() >= 0.002 && flyUpAnimationState.isStarted(), this.tickCount);
        this.glideAnimationState.animateWhen(flying && !flyUpAnimationState.isStarted(), this.tickCount);
        this.skimAnimationState.animateWhen(this.getAnimState() == 1, this.tickCount);
        this.biteAnimationState.animateWhen(this.getAnimState() == 2, this.tickCount);
    }

    @Override
    public void travel(Vec3 pTravelVector) {
        if (this.isEffectiveAi() && this.isInWater() && !this.isFlying()) {
            this.moveRelative(this.getSpeed(), pTravelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if (this.horizontalCollision) {
                final float f1 = this.getYRot() * Mth.DEG_TO_RAD;
                this.setDeltaMovement(this.getDeltaMovement().add(-Mth.sin(f1) * 0.1f, 0.05D, Mth.cos(f1) * 0.1f));
            }
        } else {
            super.travel(pTravelVector);
        }
    }

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    @Override
    protected void dive() {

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
        return null;
    }

    @Override
    public void setAttacking() {
        this.setAnimState(2);
    }

    @Override
    public boolean canUseAttack(LivingEntity entity, double attackReach, double dist) {
        return this.getAnimState() == 0 && attackReach >= dist && this.hasLineOfSight(entity);
    }

    @Override
    public double getAttackReachSqr(LivingEntity entity) {
        return this.getBbWidth() * 2.5 * this.getBbWidth() * 2.5 + entity.getBbWidth();
    }

    @Override
    public BlockState getEgg() {
        return null;
    }

    @Override
    public boolean hasEgg() {
        return false;
    }

    @Override
    public void setHasEgg(boolean b) {

    }

    @Override
    public SleepType getSleepType() {
        return SleepType.DIURNAL;
    }

    @Override
    protected void playStepSound(BlockPos pPos, BlockState pState) {
        if (!this.isFlying()) super.playStepSound(pPos, pState);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new HBAmphibiousPathNavigator(this, level);
    }

    @Override
    protected void switchNav(boolean flying) {
        if (flying) {
            this.moveControl = new FlyingMoveControl(this, 45, 7, 1.2f);
            this.navigation = new HBFlightNavigator(this, this.level());
        } else {
            this.moveControl = new SemiaquaticMoveControl(this, 999, 7, 3.0f);
            this.navigation = new HBAmphibiousPathNavigator(this, this.level());
        }
    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return false;
    }

    @Override
    public void onInsideBubbleColumn(boolean downwards) {
    }

    @Override
    public void onAboveBubbleCol(boolean downwards) {
    }

    private class SkimGoal extends Goal {
        private int cooldown = 20;
        private Vec3 pos;

        public SkimGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!GrumbleGullEntity.this.isFlying()) {
                return false;
            }
            if (this.cooldown > 0) {
                this.cooldown--;
                return false;
            }
            this.cooldown = 20 + GrumbleGullEntity.this.getRandom().nextInt(20);
            pos = findFlightPos();
            return pos != null;

        }

        @Override
        public void start() {
            GrumbleGullEntity.this.getNavigation().moveTo(this.pos.x, this.pos.y, this.pos.z, 0.9f);
        }

        @Override
        public void tick() {
            if (GrumbleGullEntity.this.getAnimState() == 0 && GrumbleGullEntity.this.getY() <= pos.y + 3) {
                GrumbleGullEntity.this.setAnimState(1);
            }
        }

        @Override
        public void stop() {
            GrumbleGullEntity.this.setAnimState(0);
        }

        @Override
        public boolean canContinueToUse() {
            return GrumbleGullEntity.this.isFlying() && GrumbleGullEntity.this.getNavigation().isInProgress() && !GrumbleGullEntity.this.getNavigation().isStuck();
        }

        protected Vec3 findFlightPos() {
            Vec3 heightAdjusted = GrumbleGullEntity.this.position().add(GrumbleGullEntity.this.getRandom().nextInt(80) - 40, 0, GrumbleGullEntity.this.getRandom().nextInt(80) - 40);
            Vec3 surface = surfacePos(heightAdjusted);
            if (surface != null) {
                heightAdjusted = new Vec3(heightAdjusted.x, surface.y + 1, heightAdjusted.z);
                BlockHitResult result = GrumbleGullEntity.this.level().clip(new ClipContext(GrumbleGullEntity.this.getEyePosition(), heightAdjusted, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, GrumbleGullEntity.this));
                if (result.getType() == HitResult.Type.MISS) {
                    return heightAdjusted;
                } else {
                    return result.getLocation();
                }
            }
            return null;
        }

        private Vec3 surfacePos(Vec3 airPosition) {
            BlockPos.MutableBlockPos ground = new BlockPos.MutableBlockPos();
            ground.set(airPosition.x, airPosition.y, airPosition.z);
            while (ground.getY() > GrumbleGullEntity.this.level().getMinBuildHeight() && GrumbleGullEntity.this.level().getFluidState(ground).isEmpty()) {
                if (GrumbleGullEntity.this.level().getBlockState(ground).isSolid()) {
                    return null;
                }
                ground.move(0, -1, 0);
            }
            return Vec3.atCenterOf(ground.below());
        }

    }
}
