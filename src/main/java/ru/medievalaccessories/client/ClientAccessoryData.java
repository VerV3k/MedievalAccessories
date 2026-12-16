package ru.medievalaccessories.client;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public final class ClientAccessoryData {
    private static final Map<UUID, String> SELECTED = new ConcurrentHashMap<>();
    private ClientAccessoryData() {}
    public static void set(UUID id, String key) {
        if (key == null || key.isEmpty()) SELECTED.remove(id);
        else SELECTED.put(id, key);
    }
    public static String get(UUID id) { return SELECTED.getOrDefault(id, ""); }
}
