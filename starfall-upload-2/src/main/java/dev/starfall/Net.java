package dev.starfall;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.List;

public final class Net {
    /** Client to server. count = 0 (just refresh), 1 or 10. */
    public record Wish(int count) implements CustomPacketPayload {
        public static final Type<Wish> TYPE = new Type<>(StarfallMod.id("wish"));
        public static final StreamCodec<RegistryFriendlyByteBuf, Wish> CODEC =
                StreamCodec.composite(ByteBufCodecs.VAR_INT, Wish::count, Wish::new);
        @Override public Type<Wish> type() { return TYPE; }
    }

    private static final StreamCodec<ByteBuf, List<Integer>> INTS = ByteBufCodecs.VAR_INT.apply(ByteBufCodecs.list());

    /** Server to client. */
    public record State(int stars, int since5, boolean guaranteed, List<Integer> results, List<Integer> history)
            implements CustomPacketPayload {
        public static final Type<State> TYPE = new Type<>(StarfallMod.id("state"));
        public static final StreamCodec<RegistryFriendlyByteBuf, State> CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, State::stars,
                ByteBufCodecs.VAR_INT, State::since5,
                ByteBufCodecs.BOOL, State::guaranteed,
                INTS, State::results,
                INTS, State::history,
                State::new);
        @Override public Type<State> type() { return TYPE; }
    }
}
