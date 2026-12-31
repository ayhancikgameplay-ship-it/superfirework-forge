package net.xiaoyu233.superfirework.network;

import com.mojang.datafixers.util.Function7;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.Utf8String;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public interface SFStreamCodecs {
    static <B, C, T1, T2, T3, T4, T5, T6, T7> StreamCodec<B, C> tuple(
            StreamCodec<? super B, T1> codec1,
            Function<C, T1> from1,
            StreamCodec<? super B, T2> codec2,
            Function<C, T2> from2,
            StreamCodec<? super B, T3> codec3,
            Function<C, T3> from3,
            StreamCodec<? super B, T4> codec4,
            Function<C, T4> from4,
            StreamCodec<? super B, T5> codec5,
            Function<C, T5> from5,
            StreamCodec<? super B, T6> codec6,
            Function<C, T6> from6,
            StreamCodec<? super B, T7> codec7,
            Function<C, T7> from7,
            Function7<T1, T2, T3, T4, T5, T6, T7, C> to
    ) {
        return new StreamCodec<B, C>() {
            @Override
            public C decode(B object) {
                T1 object2 = codec1.decode(object);
                T2 object3 = codec2.decode(object);
                T3 object4 = codec3.decode(object);
                T4 object5 = codec4.decode(object);
                T5 object6 = codec5.decode(object);
                T6 object7 = codec6.decode(object);
                T7 object8 = codec7.decode(object);
                return to.apply(object2, object3, object4, object5, object6, object7, object8);
            }

            @Override
            public void encode(B object, C object2) {
                codec1.encode(object, (T1)from1.apply(object2));
                codec2.encode(object, (T2)from2.apply(object2));
                codec3.encode(object, (T3)from3.apply(object2));
                codec4.encode(object, (T4)from4.apply(object2));
                codec5.encode(object, (T5)from5.apply(object2));
                codec6.encode(object, (T6)from6.apply(object2));
                codec7.encode(object, (T7)from7.apply(object2));
            }
        };
    }

    static <T> StreamCodec<ByteBuf, T> named(Function<String, T> nameToValue, Function<T, String> valueToName) {
        return new StreamCodec<>() {
            public T decode(ByteBuf byteBuf) {
                String i = Utf8String.read(byteBuf, 64);
                return (T) nameToValue.apply(i);
            }

            public void encode(ByteBuf byteBuf, T object) {
                String s = valueToName.apply(object);
                Utf8String.write(byteBuf, s, 64);
            }
        };
    }

    static <T> StreamCodec<ByteBuf, T> namedOptional(Function<String, Optional<T>> nameToValue, Function<T, String> valueToName, Supplier<T> defaultValue) {
        return new StreamCodec<>() {
            public T decode(ByteBuf byteBuf) {
                String i = Utf8String.read(byteBuf, 64);
                return (T) nameToValue.apply(i).orElseGet(defaultValue);
            }

            public void encode(ByteBuf byteBuf, T object) {
                String s = valueToName.apply(object);
                Utf8String.write(byteBuf, s, 64);
            }
        };
    }
}
