package net.soul.backporting_stuff.registry.particle;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.soul.backporting_stuff.registry.BSParticles;
import org.jetbrains.annotations.NotNull;

public record TrailParticleOption(Vec3 target, int color, int duration) implements ParticleOptions {
    private static final Codec<Integer> COLOR_CODEC = Codec.either(Codec.INT, ExtraCodecs.VECTOR3F)
            .xmap(either -> either
                    .map(rgb -> rgb,
                            vec -> ((int) (Mth.clamp(vec.x(), 0f, 1f) * 255) << 16) |
                                    ((int) (Mth.clamp(vec.y(), 0f, 1f) * 255) << 8) |
                                    (int) (Mth.clamp(vec.z(), 0f, 1f) * 255)),
                    Either::left);

    public static final MapCodec<TrailParticleOption> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Vec3.CODEC.fieldOf("target").forGetter(TrailParticleOption::target),
            COLOR_CODEC.fieldOf("color").forGetter(TrailParticleOption::color),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("duration", 20).forGetter(TrailParticleOption::duration)
    ).apply(instance, TrailParticleOption::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, TrailParticleOption> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.fromCodec(Vec3.CODEC), TrailParticleOption::target,
            ByteBufCodecs.INT, TrailParticleOption::color,
            ByteBufCodecs.VAR_INT, TrailParticleOption::duration,
            TrailParticleOption::new
    );

    @Override
    public @NotNull ParticleType<TrailParticleOption> getType() {
        return BSParticles.TRAIL.get();
    }
}
