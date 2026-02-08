package collections;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public final class SizeLimitedQueue<E> {
    private Queue<E> q;
    private int n;

    private SizeLimitedQueue(int n) {
        if (n < 1) throw new IllegalArgumentException();
        this.q = new LinkedList<>();
        this.n = n;
    }

    public void add(E element) {
        if (element == null) throw new NullPointerException();
        if (this.size() < this.n) {
            q.add(element);
        }
    }

    public void clear() {
        this.q = new LinkedList<>();
    }

    public boolean isAtFullCapacity() {
        return q.size() == n;
    }

    public boolean isEmpty() {
        return q.isEmpty();
    }

    public int maxSize() {
        return this.n;
    }

    public E peek() {
        return null;
    }

    public E remove() {
        if (q.isEmpty()) throw new NoSuchElementException();
        E temp = q.peek();
        q.remove(0);
        return temp;
    }

    public int size() {
        return q == null ? 0 : q.size();
    }

    E[] toArray(E[] e) {
        E[] res = (E[])new Object[e.length];
        for (int i = 0; i < e.length; i++) {
            res[i] = e[i];
        }
        return res;
    }

    Object[] toArray() {
        return (Object[]) q.toArray();
    }
}
