package com.hedge.hedges_bestiary.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.joml.Vector3f;

public class ShockWaveParticle extends AngledParticle {

    public ShockWaveParticle(ClientLevel pLevel, double pX, double pY, double pZ, SpriteSet pSprites, float yRot, float quadSize, float r, float g, float b) {
        super(pLevel, pX, pY, pZ, 0, 0, 0, pSprites, 6, quadSize, 1f, -90, yRot);
        this.setColor(r, g, b);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.remove();
        } else {
            this.setSpriteFromAge(this.sprites);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<ShockWaveParticleOptions> {
        private final SpriteSet sprites;

        public Provider(SpriteSet pSprites) {
            this.sprites = pSprites;
        }

        public Particle createParticle(ShockWaveParticleOptions options, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            Vector3f color = options.getColor();
            ShockWaveParticle p = new ShockWaveParticle(pLevel, pX, pY, pZ, this.sprites, options.getYRot(), options.getQuadSize(), color.x, color.y, color.z);
            p.pickSprite(this.sprites);
            return p;
        }

    }

}
