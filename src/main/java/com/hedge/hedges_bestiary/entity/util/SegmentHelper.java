package com.hedge.hedges_bestiary.entity.util;

import com.hedge.hedges_bestiary.util.WorldHelpers;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class SegmentHelper {
    private final float[] yawTrail;
    private final float[] prevYawTrail;
    private final float[] pitchTrail;
    private final float[] prevPitchTrail;
    private final float lerpSpeed;

    public SegmentHelper(int transformations, float lerpSpeed) {
        this.yawTrail = new float[transformations];
        this.prevYawTrail = new float[transformations];
        this.pitchTrail = new float[transformations];
        this.prevPitchTrail = new float[transformations];
        this.lerpSpeed = lerpSpeed;
    }

    public void tick(float bodyYaw, float bodyPitch, float deltaMovement) {
        deltaMovement = Math.min(deltaMovement * 5, 1.5f);
        System.arraycopy(this.yawTrail, 0, this.prevYawTrail, 0, this.yawTrail.length);
        System.arraycopy(this.pitchTrail, 0, this.prevPitchTrail, 0, this.pitchTrail.length);

        for (int i = this.yawTrail.length - 1; i > 0; i--) {
            float currentLerpSpeed = this.lerpSpeed * i * deltaMovement;
            this.yawTrail[i] = Mth.rotLerp(currentLerpSpeed, this.yawTrail[i], this.yawTrail[i - 1]);
            this.pitchTrail[i] = Mth.rotLerp(currentLerpSpeed, this.pitchTrail[i], this.pitchTrail[i - 1]);
        }
        this.yawTrail[0] = Mth.rotLerp(lerpSpeed, this.yawTrail[0], bodyYaw);
        this.pitchTrail[0] = Mth.rotLerp(lerpSpeed, this.pitchTrail[0], bodyPitch);

    }

    public void reactiveTick(float bodyYaw, float bodyPitch, float deltaMovement, Vec3 position, Level level, boolean inWater, float bodyRot) {
        deltaMovement = Math.min(deltaMovement * 5, 1.5f);
        if (inWater) {
            this.tick(bodyYaw, bodyPitch, deltaMovement);
        } else {
            System.arraycopy(this.yawTrail, 0, this.prevYawTrail, 0, this.yawTrail.length);
            System.arraycopy(this.pitchTrail, 0, this.prevPitchTrail, 0, this.pitchTrail.length);
            Vec3 v = position.subtract(Vec3.directionFromRotation(-bodyPitch, bodyRot).scale(1.5f));
            this.yawTrail[0] = Mth.rotLerp(lerpSpeed, this.yawTrail[0], bodyYaw);
            BlockState state = level.getBlockState(WorldHelpers.fromVec3(v));

            if (!state.isSolid()) {
                this.pitchTrail[0] = Mth.rotLerp(this.lerpSpeed, this.pitchTrail[0], level.getBlockState(WorldHelpers.fromVec3(v).below()).isSolid() ? 0 : -2);
            } else {
                this.pitchTrail[0] = Mth.rotLerp(this.lerpSpeed, this.pitchTrail[0], 2);
            }
            bodyRot = Mth.wrapDegrees(bodyRot + this.yawTrail[0]);
            bodyPitch = Mth.wrapDegrees(bodyPitch + this.pitchTrail[0] * 10);
            v = v.subtract(Vec3.directionFromRotation(bodyPitch, bodyRot).scale(1.5f));
            for (int i = 1; i < this.yawTrail.length; i++) {
                float currentLerpSpeed = this.lerpSpeed * i * deltaMovement;
                this.yawTrail[i] = Mth.rotLerp(currentLerpSpeed, this.yawTrail[i], this.prevYawTrail[i - 1]);
                state = level.getBlockState(WorldHelpers.fromVec3(v));
                if (!state.isSolid()) {
                    this.pitchTrail[i] = Mth.rotLerp(this.lerpSpeed * i, this.pitchTrail[i], level.getBlockState(WorldHelpers.fromVec3(v).below()).isSolid() ? -this.pitchTrail[i - 1] : -2);
                } else {
                    this.pitchTrail[i] = Mth.rotLerp(this.lerpSpeed * i, this.pitchTrail[i], 2);
                }
                bodyRot = Mth.wrapDegrees(bodyRot + this.yawTrail[i]);
                bodyPitch = Mth.wrapDegrees(bodyPitch + this.pitchTrail[i] * 10);
                v = v.subtract(Vec3.directionFromRotation(bodyPitch, bodyRot).scale(1.5f));
            }
        }

    }



    public float getYawAtIndex(int index, float partialTicks) {
        return Mth.rotLerp(partialTicks, this.prevYawTrail[index], this.yawTrail[index]);
    }
    public float getPitchAtIndex(int index, float partialTicks) {
        return Mth.rotLerp(partialTicks, this.prevPitchTrail[index], this.pitchTrail[index]);
    }
}
