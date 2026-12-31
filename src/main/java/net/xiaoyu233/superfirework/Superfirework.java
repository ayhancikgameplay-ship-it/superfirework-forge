package net.xiaoyu233.superfirework;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.xiaoyu233.superfirework.component.SFComponents;
import net.xiaoyu233.superfirework.entity.SFEntityTypes;
import net.xiaoyu233.superfirework.item.SFItems;
import net.xiaoyu233.superfirework.particle.SFParticleTypes;

public final class Superfirework {

    public static final String MOD_ID = "superfirework";

    public static void init(IEventBus modBus) {
        SFComponents.COMPONENTS.register(modBus);
        SFEntityTypes.ENTITY_TYPES.register(modBus);
        SFItems.ITEMS.register(modBus);
        SFParticleTypes.PARTICLE_TYPES.register(modBus);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
