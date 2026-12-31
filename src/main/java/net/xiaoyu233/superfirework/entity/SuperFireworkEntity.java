package net.xiaoyu233.superfirework.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.level.Level;
import net.xiaoyu233.superfirework.client.SuperFireworkExplosionEffects;
import net.xiaoyu233.superfirework.component.SFComponents;
import net.xiaoyu233.superfirework.component.SuperFireworkComponent;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SuperFireworkEntity extends FireworkRocketEntity {
    private static final EntityDataAccessor<Boolean> CLONE = SynchedEntityData.defineId(SuperFireworkEntity.class, EntityDataSerializers.BOOLEAN);

    public SuperFireworkEntity(EntityType<SuperFireworkEntity> type, Level level) {
        super(type, level);
    }

    public SuperFireworkEntity(Level level, double x, double y, double z, ItemStack stack) {
        super(SFEntityTypes.SUPER_FIREWORK.get(), level);
        this.setPos(x, y, z);
        int i = 1;
        this.entityData.set(DATA_ID_FIREWORKS_ITEM, stack.copy());
        SuperFireworkComponent component = stack.get(SFComponents.SUPER_FIREWORK_COMPONENT.get());
        if (component != null) {
            i += component.flightDuration();
        }

        this.setDeltaMovement(this.random.triangle(0.0D, 0.002297), 0.05, this.random.triangle(0.0D, 0.002297));
        this.lifetime = 10 * i + this.random.nextInt(6) + this.random.nextInt(7);
    }

    public SuperFireworkEntity(Level level, @Nullable Entity owner, double x, double y, double z, ItemStack stack) {
        this(level, x, y, z, stack);
        this.setOwner(owner);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == EntityEvent.FIREWORKS_EXPLODE && this.level().isClientSide) {
            if (!this.hasExplosion()) {
                for (int i = 0; i < this.random.nextInt(3) + 2; ++i) {
                    this.level().addParticle(ParticleTypes.POOF, this.getX(), this.getY(), this.getZ(), this.random.nextGaussian() * 0.05, 0.005, this.random.nextGaussian() * 0.05);
                }
            } else {
                SuperFireworkExplosionEffects.explode(this);
            }
            return;
        }

        super.handleEntityEvent(id);
    }

    @Override
    protected List<FireworkExplosion> getExplosions() {
        //DUMMY EXPLOSION
        return List.of(FireworkExplosion.DEFAULT);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CLONE, false);
    }

    @Override
    protected void dealExplosionDamage(ServerLevel level) {
        super.dealExplosionDamage(level);
        if (this.isClone()) {
            int lifeTime = 10 + this.random.nextInt(5);
            for (double motionX = -0.5d; motionX < 0.6d; motionX += 1d) {
                for (double motionZ = -0.5d; motionZ < 0.6d; motionZ += 1d) {
                    SuperFireworkEntity sub = new SuperFireworkEntity(level, this.getOwner(), this.getX(), this.getY(), this.getZ(), this.getItem()).setLifetime(lifeTime);
                    sub.getEntityData().set(DATA_SHOT_AT_ANGLE, true);
                    sub.setClone(false);
                    sub.setDeltaMovement(motionX, 0.3, motionZ);
                    level.addFreshEntity(sub);
                }
            }
        }
    }

    public SuperFireworkEntity setLifetime(int lifetime) {
        this.lifetime = lifetime;
        return this;
    }

    private boolean isClone() {
        return this.entityData.get(CLONE);
    }

    public void setClone(boolean clone) {
        this.entityData.set(CLONE, clone);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Clone")) {
            this.setClone(tag.getBoolean("Clone"));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Clone", this.isClone());
    }
}
