package net.xiaoyu233.superfirework.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.xiaoyu233.superfirework.Superfirework;

public class SFEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, Superfirework.MOD_ID);
    public static final RegistryObject<EntityType<SuperFireworkEntity>> SUPER_FIREWORK = ENTITY_TYPES.register("super_firework",
            () -> EntityType.Builder.<SuperFireworkEntity>of(SuperFireworkEntity::new, MobCategory.MISC)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Superfirework.id("super_firework"))));
}
