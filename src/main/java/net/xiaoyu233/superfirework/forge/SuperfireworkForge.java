package net.xiaoyu233.superfirework.forge;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.xiaoyu233.superfirework.Superfirework;
import net.xiaoyu233.superfirework.item.SFItems;

@Mod(Superfirework.MOD_ID)
public final class SuperfireworkForge {
    public SuperfireworkForge(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        Superfirework.init(modBus);

        DeferredRegister<CreativeModeTab> tabs = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Superfirework.MOD_ID);
        tabs.register(Superfirework.MOD_ID, () -> CreativeModeTab.builder()
                .title(Component.translatable("item_group." + Superfirework.MOD_ID + ".name"))
                .icon(() -> new ItemStack(SFItems.SUPER_FIREWORK.get()))
                .displayItems(SFItems::addCreativeGroupEntries)
                .build());
        tabs.register(modBus);

        modBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(SFItems::registerDispenser));
    }
}
