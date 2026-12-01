package net.soul.backporting_stuff.registry;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.soul.backporting_stuff.registry.particle.TrailParticleOption;
import org.jetbrains.annotations.NotNull;

public class BSParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, "minecraft");

    public static final DeferredHolder<ParticleType<?>, ParticleType<BlockParticleOption>> BLOCK_CRUMBLE = PARTICLES.register("block_crumble",
            () -> new ParticleType<BlockParticleOption>(false) {
                @Override
                public @NotNull MapCodec<BlockParticleOption> codec() {
                    return BlockParticleOption.codec(this);
                }
                @Override
                public @NotNull StreamCodec<? super RegistryFriendlyByteBuf, BlockParticleOption> streamCodec() {
                    return BlockParticleOption.streamCodec(this);
                }
    });

    public static final DeferredHolder<ParticleType<?>, ParticleType<TrailParticleOption>> TRAIL = PARTICLES.register("trail",
            () -> new ParticleType<TrailParticleOption>(false) {
                @Override
                public @NotNull MapCodec<TrailParticleOption> codec() {
                    return TrailParticleOption.CODEC;
                }

                @Override
                public @NotNull StreamCodec<? super RegistryFriendlyByteBuf, TrailParticleOption> streamCodec() {
                    return TrailParticleOption.STREAM_CODEC;
                }
    });

    public static void register(IEventBus bus) {
        PARTICLES.register(bus);
    }
}
