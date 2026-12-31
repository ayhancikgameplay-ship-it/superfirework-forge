package net.xiaoyu233.superfirework.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.List;
import java.util.function.Consumer;

public record SuperFireworkComponent(int flightDuration, List<SuperFireworkExplosionComponent> explosions, boolean isClone) implements TooltipProvider {
    public static final int MAX_EXPLOSIONS = 256;
    public static final Codec<SuperFireworkComponent> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ExtraCodecs.UNSIGNED_BYTE.optionalFieldOf("flight_duration", 0).forGetter(SuperFireworkComponent::flightDuration),
                            SuperFireworkExplosionComponent.CODEC.sizeLimitedListOf(MAX_EXPLOSIONS).optionalFieldOf("explosions", List.of()).forGetter(SuperFireworkComponent::explosions),
                            Codec.BOOL.optionalFieldOf("is_clone", false).forGetter(SuperFireworkComponent::isClone)
                    )
                    .apply(instance, SuperFireworkComponent::new)
    );
    public static final StreamCodec<ByteBuf, SuperFireworkComponent> PACKET_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            SuperFireworkComponent::flightDuration,
            SuperFireworkExplosionComponent.PACKET_CODEC.apply(ByteBufCodecs.list(MAX_EXPLOSIONS)),
            SuperFireworkComponent::explosions,
            ByteBufCodecs.BOOL,
            SuperFireworkComponent::isClone,
            SuperFireworkComponent::new
    );

    public SuperFireworkComponent {
        if (explosions.size() > MAX_EXPLOSIONS) {
            throw new IllegalArgumentException("Got " + explosions.size() + " explosions, but maximum is " + MAX_EXPLOSIONS);
        }
    }

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag type) {
        if (this.flightDuration > 0) {
            tooltip.accept(
                    Component.translatable("item.minecraft.firework_rocket.flight").append(CommonComponents.SPACE).append(String.valueOf(this.flightDuration)).withStyle(ChatFormatting.GRAY)
            );
        }

        for (SuperFireworkExplosionComponent explosion : this.explosions) {
            explosion.appendShapeTooltip(tooltip);
            explosion.appendOptionalTooltip(text -> tooltip.accept(Component.literal("  ").append(text)));
        }
    }
}
