
package ru.medievalaccessories.client;

import java.util.UUID;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ClientAccessoryData {

    private static final Map<UUID, String> SELECTED =
        new ConcurrentHashMap<>();

    private ClientAccessoryData() {}

    public static void set(UUID id, String keys) {
        if (keys == null || keys.isBlank()) {
            SELECTED.remove(id);
        } else {
            SELECTED.put(id, keys);
        }
    }

    public static String get(UUID id) {
        return SELECTED.getOrDefault(id, "");
    }

    public static boolean has(UUID id, String key) {
        String selected = get(id);

        if (selected.isEmpty()) {
            return false;
        }

        for (String accessory : selected.split(",")) {
            if (accessory.trim().equals(key)) {
                return true;
            }
        }

        return false;
    }

    public static void clear(UUID id) {
        SELECTED.remove(id);
    }
}