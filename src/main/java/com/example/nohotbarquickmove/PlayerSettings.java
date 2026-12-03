package com.example.nohotbarquickmove;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.world.entity.player.Player;

public final class PlayerSettings {
    public record Settings(boolean quickMove, boolean pickup) {
    }

    private static final Map<UUID, Settings> MAP = new ConcurrentHashMap<>();

    /** Заполняется только на клиенте: текущие значения из меню мода. */
    public static volatile Supplier<Settings> LOCAL = null;

    private PlayerSettings() {
    }

    public static void set(UUID id, boolean quickMove, boolean pickup) {
        MAP.put(id, new Settings(quickMove, pickup));
    }

    public static void remove(UUID id) {
        MAP.remove(id);
    }

    public static boolean quickMoveEnabled(Player player) {
        Settings s = resolve(player);
        return s != null && s.quickMove();
    }

    public static boolean pickupEnabled(Player player) {
        Settings s = resolve(player);
        return s != null && s.pickup();
    }

    private static Settings resolve(Player player) {
        // Клиент (для предсказания) берёт свои настройки напрямую
        if (player.level().isClientSide) {
            return LOCAL == null ? null : LOCAL.get();
        }
        Settings s = MAP.get(player.getUUID());
        if (s != null) {
            return s;
        }
        // Одиночная игра: владелец мира берёт значения из своего меню
        var server = player.getServer();
        if (LOCAL != null && server != null && server.isSingleplayerOwner(player.getGameProfile())) {
            return LOCAL.get();
        }
        return null; // нет мода у игрока: ваниль
    }
}