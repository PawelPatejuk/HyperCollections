package collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class Multiset<E> {
    private Map<E, Integer> m;

    private Multiset() {
        this.m = new HashMap<>();
    }

    public void add(E element) {
        m.put(element, m.containsKey(element) ? m.get(element) + 1 : 1);
    }

    public void add(E element, int occurrences) {
        m.put(element, m.containsKey(element) ? m.get(element) + occurrences : occurrences);
    }

    public boolean contains(E element) {
        return m.containsKey(element);
    }

    public int count(E element) {
        return m.getOrDefault(element, 0);
    }

    public Set<E> elementSet() {
        return m.keySet();
    }

    public void remove(E element) {
        if (m.containsKey(element)) {
            m.put(element, m.get(element) - 1);
            if (m.get(element) == 0) m.remove(element);
        }
    }
}
