package net.xiaoyu233.superfirework.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.world.phys.Vec3;
import net.xiaoyu233.superfirework.component.SFComponents;
import net.xiaoyu233.superfirework.entity.SuperFireworkEntity;
import net.xiaoyu233.superfirework.particle.SuperFireworkParticle;

public final class SuperFireworkExplosionEffects {
    public static void explode(SuperFireworkEntity entity) {
        var component = entity.getItem().get(SFComponents.SUPER_FIREWORK_COMPONENT.get());
        if (component == null) {
            return;
        }
        Vec3 velocity = entity.getDeltaMovement();
        ParticleEngine engine = Minecraft.getInstance().particleEngine;
        engine.add(new SuperFireworkParticle.Starter((ClientLevel) entity.level(), entity.getX(), entity.getY(), entity.getZ(),
                velocity.x, velocity.y, velocity.z, engine, component.explosions()));
    }
}
