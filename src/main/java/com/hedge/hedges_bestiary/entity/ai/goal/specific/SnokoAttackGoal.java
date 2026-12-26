package com.hedge.hedges_bestiary.entity.ai.goal.specific;

import com.hedge.hedges_bestiary.entity.ai.goal.GenericMeleeGoal;
import com.hedge.hedges_bestiary.entity.living.SnokoEntity;
import com.hedge.hedges_bestiary.entity.util.AttackHelpers;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class SnokoAttackGoal extends GenericMeleeGoal<SnokoEntity> {
    public SnokoAttackGoal(SnokoEntity pMob) {
        super(pMob, 1.4f);
    }

    @Override
    public void tick() {
        LivingEntity target = this.mob.getTarget();
        int animState = this.mob.getAnimState();
        this.attackReach = this.mob.getAttackReachSqr(target);
        this.dist = this.mob.distanceToSqr(target);
        if (animState < 3) {
            if (this.attackReach < dist) {
                this.tickPath(target);
            } else {
                this.mob.lookAt(target, 30f, 30f);
                this.mob.getLookControl().setLookAt(target, 30f, 30f);
            }
            if (animState == 0) {
                if (this.mob.canBury(attackReach, dist)) {
                    this.mob.getNavigation().stop();
                    this.mob.setAnimState(4);
                } else if (this.mob.canUseAttack(target, attackReach, dist)) {
                    this.mob.setAttacking();
                }
            }
        } else if (animState == 4) {
            this.mob.lookAt(target, 6f, 6f);
            this.mob.getLookControl().setLookAt(target, 6f, 6f);
            if (this.mob.canJump(attackReach, dist)) {
                this.jump(target);
            }
        }

    }

    private void jump(LivingEntity target) {
        this.mob.getNavigation().stop();
        Vec3 towardTarget = target.position().subtract(this.mob.position()).normalize();
        Vec3 dashVector = new Vec3(towardTarget.x, 0.5, towardTarget.z).normalize().scale(2.4);
        this.mob.setDeltaMovement(dashVector);
        float yaw = (float)(Mth.atan2(dashVector.z, dashVector.x) * (Mth.RAD_TO_DEG)) - 90.0F;
        float pitch = (float)(-(Mth.atan2(dashVector.y, Mth.sqrt((float)(dashVector.x * dashVector.x + dashVector.z * dashVector.z))) * (Mth.RAD_TO_DEG))) * 0.5f;

        this.mob.setYHeadRot(yaw);
        this.mob.setYRot(yaw);

        this.mob.setXRot(pitch);
        this.mob.setAnimState(3);
        List<LivingEntity> hit = AttackHelpers.zoneHitbox(this.mob, Vec3.ZERO, 3, 2, 3, 8);
        for (LivingEntity entity : hit) {
            this.mob.doHurtTarget(entity);
        }
    }
}
