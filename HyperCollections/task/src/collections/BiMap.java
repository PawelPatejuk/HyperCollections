package collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class BiMap<K, V> {
    private Map<K, V> m;

    private BiMap(Map<K, V> m) {
        this.m = m;
    }

    private BiMap() {
        this.m = new HashMap<>();
    }

    public V put(K k, V v) {
        if (m.containsKey(k) || m.containsValue(v)) {
            throw new IllegalArgumentException();
        }
        m.put(k, v);
        return v;
    }

    public void putAll(Map<K, V> map) {
        for (var entry : map.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }

    public Set<V> values() {
        return (Set<V>)(m.values());
    }

    public V forcePut(K k, V v) {
        m.put(k, v);
        return v;
    }

    public BiMap<V, K> inverse() {
        BiMap<V, K> b = new BiMap<>();
        for (var entry : m.entrySet()) {
            b.put(entry.getValue(), entry.getKey());
        }
        return b;
    }
}
