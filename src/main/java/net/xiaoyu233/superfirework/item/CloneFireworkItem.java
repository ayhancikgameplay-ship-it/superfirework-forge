package net.xiaoyu233.superfirework.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.xiaoyu233.superfirework.entity.SuperFireworkEntity;

public class CloneFireworkItem extends SuperFireworkItem {

    public CloneFireworkItem(Properties properties) {
        super(properties);
    }

    @Override
    protected void configureFireworkEntity(UseOnContext context, ItemStack stack, SuperFireworkEntity firework) {
        super.configureFireworkEntity(context, stack, firework);
        firework.setClone(true);
    }
}
