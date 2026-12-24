package dev.starfall.wish;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.starfall.StarfallMod;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Pity, history and daily gift state, saved with the world. */
public class WishData extends SavedData {
    public static final class Entry {
        public final WishLogic.Pity pity = new WishLogic.Pity();
        public long lastGiftDay = -1;
        public int[] history = new int[0];

        public void remember(int reward) {
            int[] next = new int[Math.min(history.length + 1, 40)];
            next[0] = reward;
            System.arraycopy(history, 0, next, 1, next.length - 1);
            history = next;
        }
    }

    private static final Codec<Entry> ENTRY = RecordCodecBuilder.create(i -> i.group(
            Codec.INT.fieldOf("since5").forGetter(e -> e.pity.since5),
            Codec.INT.fieldOf("since4").forGetter(e -> e.pity.since4),
            Codec.BOOL.fieldOf("guaranteed").forGetter(e -> e.pity.guaranteed),
            Codec.LONG.fieldOf("gift").forGetter(e -> e.lastGiftDay),
            Codec.INT.listOf().fieldOf("history").forGetter(e -> Arrays.stream(e.history).boxed().toList())
    ).apply(i, (since5, since4, guaranteed, gift, history) -> {
        Entry e = new Entry();
        e.pity.since5 = since5;
        e.pity.since4 = since4;
        e.pity.guaranteed = guaranteed;
        e.lastGiftDay = gift;
        e.history = history.stream().mapToInt(Integer::intValue).toArray();
        return e;
    }));

    private static final Codec<WishData> CODEC = Codec.unboundedMap(UUIDUtil.STRING_CODEC, ENTRY).xmap(map -> {
        WishData data = new WishData();
        data.players.putAll(map);
        return data;
    }, data -> data.players);

    private static final SavedDataType<WishData> TYPE =
            new SavedDataType<>(StarfallMod.id("wishes"), WishData::new, CODEC, null);

    private final Map<UUID, Entry> players = new HashMap<>();

    public Entry get(UUID id) {
        setDirty();
        return players.computeIfAbsent(id, k -> new Entry());
    }

    public static WishData of(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(TYPE);
    }
}
