package com.hedge.hedges_bestiary.entity.ai.goal.specific;

import com.hedge.hedges_bestiary.entity.ai.goal.GenericMeleeGoal;
import com.hedge.hedges_bestiary.entity.living.FormibosEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;

public class FormibosAttackGoal extends GenericMeleeGoal<FormibosEntity> {
    public FormibosAttackGoal(FormibosEntity mob) {
        super(mob, 1.4);
    }

    @Override
    public void tick() {
        LivingEntity target = this.mob.getTarget();
        int animState = this.mob.getAnimState();
        this.attackReach = this.mob.getAttackReachSqr(target);
        this.dist = this.mob.distanceToSqr(target);
        if ((animState < 2 || animState == 4) && this.attackReach < this.dist) {
            this.tickPath(target);
        } else {
            if (animState == 7) {
                this.mob.lookAt(target, 2f, 2);
                this.mob.getLookControl().setLookAt(target, 2f, 2f);
            } else {
                this.mob.lookAt(target, 30f, 30f);
                this.mob.getLookControl().setLookAt(target, 30f, 30f);
            }
        }
        if (animState == 0) {
             if (this.mob.canGoad(attackReach, dist)) {
                target.setLastHurtByMob(mob);
                if (target instanceof PathfinderMob e && e.getTarget() != mob) {
                    e.setTarget(this.mob);
                }
                mob.getNavigation().stop();
                mob.setAnimState(3);
            } else if (this.mob.canCharge(attackReach, dist)) {
                 mob.getNavigation().stop();
                 mob.setAnimState(6);
             } else if (this.mob.canGuard(attackReach, dist)) {
                mob.getNavigation().stop();
                this.mob.setAnimState(4);
            } else if (this.mob.canUseAttack(target, attackReach, dist)) {
                this.mob.setAttacking();
            }
        }
    }
}
