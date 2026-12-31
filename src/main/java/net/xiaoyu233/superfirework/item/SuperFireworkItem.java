package net.xiaoyu233.superfirework.item;

import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.xiaoyu233.superfirework.component.SFComponents;
import net.xiaoyu233.superfirework.entity.SuperFireworkEntity;
import net.xiaoyu233.superfirework.util.FireworkUtil;

public class SuperFireworkItem extends FireworkRocketItem {
    public SuperFireworkItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (!level.isClientSide) {
            ItemStack stack = context.getItemInHand();
            Vec3 hit = context.getClickLocation();
            Direction side = context.getClickedFace();
            SuperFireworkEntity firework = new SuperFireworkEntity(level, context.getPlayer(),
                    hit.x + side.getStepX() * 0.15, hit.y + side.getStepY() * 0.15, hit.z + side.getStepZ() * 0.15, stack);
            configureFireworkEntity(context, stack, firework);
            level.addFreshEntity(firework);
            stack.shrink(1);
        }

        return level.isClientSide ? InteractionResult.SUCCESS : InteractionResult.CONSUME;
    }

    protected void configureFireworkEntity(UseOnContext context, ItemStack stack, SuperFireworkEntity firework) {
        if (stack.get(SFComponents.SUPER_FIREWORK_COMPONENT.get()).explosions().isEmpty()) {
            firework.readAdditionalSaveData(FireworkUtil.getRandomFireworkTag(context.getLevel().random));
        }
    }
}
