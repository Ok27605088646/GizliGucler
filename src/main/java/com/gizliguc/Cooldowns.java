package com.gizliguc;

import java.util.HashMap;
import java.util.Map;

/** Bekleme süreleri. Zaman dışarıdan verilir, böylece test edilebilir. */
public final class Cooldowns {

    private final Map<String, Long> until = new HashMap<>();

    public void set(String key, long now, long millis) {
        until.put(key, now + millis);
    }

    public long left(String key, long now) {
        Long t = until.get(key);
        return t == null ? 0 : Math.max(0, t - now);
    }

    public void clear() {
        until.clear();
    }
}
