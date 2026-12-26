package com.hedge.hedges_bestiary.client.particle;

import com.hedge.hedges_bestiary.registry.HBParticles;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.FastColor;
import org.joml.Vector3f;

public class ShockWaveParticleOptions implements ParticleOptions {
    private final Vector3f color;
    private final float yRot;
    private final float quadSize;

    public ShockWaveParticleOptions(float yRot, float quadSize,  int color) {
        this.yRot = yRot;
        float r = Math.min(FastColor.ARGB32.red(color) / 255F, 1);
        float g = Math.min(FastColor.ARGB32.green(color) / 255F, 1);
        float b = Math.min(FastColor.ARGB32.blue(color) / 255F, 1);

        this.quadSize = quadSize;
        this.color = new Vector3f(r, g, b);
    }

    public ShockWaveParticleOptions(float yRot, float quadSize, float r, float g, float b) {
        this.yRot = yRot;
        this.quadSize = quadSize;
        this.color = new Vector3f(r, g, b);
    }

    public float getYRot() {
        return this.yRot;
    }
    public float getQuadSize() {return this.quadSize;}
    public static final MapCodec<ShockWaveParticleOptions> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    instance.group(
                            Codec.FLOAT.fieldOf("yRot").forGetter(ShockWaveParticleOptions::getYRot),
                            Codec.FLOAT.fieldOf("quadSize").forGetter(ShockWaveParticleOptions::getQuadSize),
                            Codec.FLOAT.fieldOf("r").forGetter(o -> o.getColor().x),
                            Codec.FLOAT.fieldOf("g").forGetter(o -> o.getColor().y),
                            Codec.FLOAT.fieldOf("b").forGetter(o -> o.getColor().z)

                            ).apply(instance, ShockWaveParticleOptions::new)
            );

    public static StreamCodec<? super ByteBuf, ShockWaveParticleOptions> STREAM_CODEC = StreamCodec.of(
            (buf, option) -> {
                buf.writeFloat(option.yRot);
                buf.writeFloat(option.quadSize);
                buf.writeFloat(option.color.x);
                buf.writeFloat(option.color.y);
                buf.writeFloat(option.color.z);
            },
            (buf) -> new ShockWaveParticleOptions(buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat())
    );

    public Vector3f getColor() {
        return this.color;
    }

    @Override
    public ParticleType<?> getType() {
        return HBParticles.SHOCKWAVE.get();
    }

}
