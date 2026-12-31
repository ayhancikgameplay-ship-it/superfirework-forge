package net.xiaoyu233.superfirework.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.xiaoyu233.superfirework.Superfirework;
import net.xiaoyu233.superfirework.component.SFComponents;
import net.xiaoyu233.superfirework.component.SuperFireworkComponent;
import net.xiaoyu233.superfirework.entity.SuperFireworkEntity;

import java.util.List;

import static net.xiaoyu233.superfirework.util.FireworkUtil.getRandomFireworkTag;

public class SFItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Superfirework.MOD_ID);
    public static final RegistryObject<SuperFireworkItem> SUPER_FIREWORK = ITEMS.register("super_firework",
            () -> new SuperFireworkItem(properties("super_firework")
                    .component(SFComponents.SUPER_FIREWORK_COMPONENT.get(), new SuperFireworkComponent(1, List.of(), false))));
    public static final RegistryObject<Item> CLONE_FIREWORK = ITEMS.register("clone_firework",
            () -> new CloneFireworkItem(properties("clone_firework")
                    .component(SFComponents.SUPER_FIREWORK_COMPONENT.get(), new SuperFireworkComponent(1, List.of(), true))));

    private static Item.Properties properties(String name) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Superfirework.id(name)));
    }

    public static void addCreativeGroupEntries(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        output.accept(SUPER_FIREWORK.get());
        output.accept(CLONE_FIREWORK.get());
    }

    public static void registerDispenser() {
        DispenserBlock.registerBehavior(SUPER_FIREWORK.get(), (source, stack) -> {
            source.level().addFreshEntity(createFireworkEntity(source, stack));
            stack.shrink(1);
            return stack;
        });
    }

    private static SuperFireworkEntity createFireworkEntity(BlockSource source, ItemStack stack) {
        Direction facing = source.state().getValue(DispenserBlock.FACING);
        BlockPos pos = source.pos();
        double x = pos.getX() + (double) facing.getStepX();
        double y = (float) pos.getY() + 0.2F;
        double z = pos.getZ() + (double) facing.getStepZ();
        SuperFireworkEntity firework = new SuperFireworkEntity(source.level(), null, x, y, z, stack);
        if (stack.get(SFComponents.SUPER_FIREWORK_COMPONENT.get()).explosions().isEmpty()) {
            firework.readAdditionalSaveData(getRandomFireworkTag(source.level().random));
        }
        return firework;
    }
}
