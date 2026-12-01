package net.soul.backporting_stuff.registry.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class TrailParticle extends TextureSheetParticle {
    private final Vec3 startPos;
    private final Vec3 targetPos;

    protected TrailParticle(ClientLevel level, double x, double y, double z, TrailParticleOption option, SpriteSet sprites) {
        super(level, x, y, z, 0, 0, 0);
        this.startPos = new Vec3(x, y, z);
        this.targetPos = option.target();
        this.lifetime = Math.max(1, option.duration());
        this.hasPhysics = false;
        this.quadSize = 0.08F;

        int rgb = option.color();
        this.rCol = ((rgb >> 16) & 0xFF) / 255.0F;
        this.gCol = ((rgb >> 8) & 0xFF) / 255.0F;
        this.bCol = (rgb & 0xFF) / 255.0F;
        this.pickSprite(sprites);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.remove();
            return;
        }
        float t = (float) this.age / (float) this.lifetime;
        float progress = t * t * t;
        this.x = Mth.lerp(progress, this.startPos.x, this.targetPos.x);
        this.y = Mth.lerp(progress, this.startPos.y, this.targetPos.y);
        this.z = Mth.lerp(progress, this.startPos.z, this.targetPos.z);
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    public static class Provider implements ParticleProvider<TrailParticleOption> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(@NotNull TrailParticleOption option, @NotNull ClientLevel level,
                                       double x, double y, double z, double xd, double yd, double zd) {
            return new TrailParticle(level, x, y, z, option, this.sprites);
        }
    }
}
