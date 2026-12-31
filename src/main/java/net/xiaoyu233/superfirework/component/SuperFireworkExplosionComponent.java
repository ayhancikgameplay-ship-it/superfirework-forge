package net.xiaoyu233.superfirework.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.xiaoyu233.superfirework.particle.ParticleConfig;
import net.xiaoyu233.superfirework.particle.explosions.FireworkExplosion;

import java.util.function.Consumer;

public record SuperFireworkExplosionComponent(FireworkExplosion<?> shape, int size, double speed, boolean flash, ParticleConfig config) implements TooltipProvider {
    public static final Codec<SuperFireworkExplosionComponent> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            FireworkExplosion.CODEC.fieldOf("shape").forGetter(SuperFireworkExplosionComponent::shape),
                            ExtraCodecs.POSITIVE_INT.fieldOf("size").forGetter(SuperFireworkExplosionComponent::size),
                            Codec.DOUBLE.fieldOf("speed").forGetter(SuperFireworkExplosionComponent::speed),
                            Codec.BOOL.optionalFieldOf("flash", true).forGetter(SuperFireworkExplosionComponent::flash),
                            ParticleConfig.CODEC.fieldOf("particle").forGetter(SuperFireworkExplosionComponent::config)
                    )
                    .apply(instance, SuperFireworkExplosionComponent::new)
    );
    public static final StreamCodec<ByteBuf, SuperFireworkExplosionComponent> PACKET_CODEC = StreamCodec.composite(
            FireworkExplosion.PACKET_CODEC,
            SuperFireworkExplosionComponent::shape,
            ByteBufCodecs.INT,
            SuperFireworkExplosionComponent::size,
            ByteBufCodecs.DOUBLE,
            SuperFireworkExplosionComponent::speed,
            ByteBufCodecs.BOOL,
            SuperFireworkExplosionComponent::flash,
            ParticleConfig.PACKET_CODEC,
            SuperFireworkExplosionComponent::config,
            SuperFireworkExplosionComponent::new
    );
    private static final Component CUSTOM_COLOR_TEXT = Component.translatable("item.minecraft.firework_star.custom_color");

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag type) {
        this.appendShapeTooltip(tooltip);
        this.appendOptionalTooltip(tooltip);
    }

    public void appendShapeTooltip(Consumer<Component> consumer) {
        consumer.accept(Component.literal(this.shape.getType().getName()).withStyle(ChatFormatting.GRAY));
    }

    public void appendOptionalTooltip(Consumer<Component> consumer) {
        if (!this.config.colors().isEmpty()) {
            consumer.accept(appendColorsTooltipText(Component.empty().withStyle(ChatFormatting.GRAY), this.config.colors()));
        }

        if (!this.config.fadeColors().isEmpty()) {
            consumer.accept(appendColorsTooltipText(
                    Component.translatable("item.minecraft.firework_star.fade_to").append(CommonComponents.SPACE).withStyle(ChatFormatting.GRAY),
                    this.config.fadeColors()));
        }

        if (this.config.trail()) {
            consumer.accept(Component.translatable("item.minecraft.firework_star.trail").withStyle(ChatFormatting.GRAY));
        }

        if (this.config.flicker()) {
            consumer.accept(Component.translatable("item.minecraft.firework_star.flicker").withStyle(ChatFormatting.GRAY));
        }
    }

    private static Component appendColorsTooltipText(MutableComponent text, IntList colors) {
        for (int i = 0; i < colors.size(); i++) {
            if (i > 0) {
                text.append(", ");
            }
            text.append(getColorText(colors.getInt(i)));
        }
        return text;
    }

    private static Component getColorText(int color) {
        DyeColor dyeColor = DyeColor.byFireworkColor(color);
        return dyeColor == null ? CUSTOM_COLOR_TEXT : Component.translatable("item.minecraft.firework_star." + dyeColor.getName());
    }
}
