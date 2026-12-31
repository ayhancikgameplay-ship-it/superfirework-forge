package net.xiaoyu233.superfirework.component;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.xiaoyu233.superfirework.Superfirework;

public class SFComponents {
    public static final DeferredRegister<DataComponentType<?>> COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Superfirework.MOD_ID);
    public static final RegistryObject<DataComponentType<SuperFireworkComponent>> SUPER_FIREWORK_COMPONENT = COMPONENTS.register(
            "super_firework", () -> DataComponentType.<SuperFireworkComponent>builder()
                    .persistent(SuperFireworkComponent.CODEC)
                    .networkSynchronized(SuperFireworkComponent.PACKET_CODEC)
                    .build()
    );
}
