package collections;

public final class Range<E> {
    private static final Object NEGATIVE_INFINITY = new Object();
    private static final Object POSITIVE_INFINITY = new Object();

    private Object left;
    private Object right;
    private boolean leftIncluded;
    private boolean rightIncluded;

    private Range(Object left, Object right, boolean leftIncluded, boolean rightIncluded) {
        if (left == null || right == null) throw new NullPointerException();
        if (((Comparable) left).compareTo(right) > 0) throw new IllegalArgumentException();
        this.left = left;
        this.right = right;
        this.leftIncluded = leftIncluded;
        this.rightIncluded = rightIncluded;

    }

    public Range<E> open(E a, E b) {
        return new Range<E>(a, b, false, false);
    }

    public Range<E> closed(E a, E b) {
        return new Range<E>(a, b, true, true);
    }

    public Range<E> openClosed(E a, E b) {
        return new Range<E>(a, b, true, false);
    }

    public Range<E> closedOpen(E a, E b) {
        return new Range<E>(a, b, false, true);
    }

    public Range<E> greaterThan(E a) {
        return new Range<E>(a, POSITIVE_INFINITY, false, false);
    }

    public Range<E> atLeast(E a) {
        return new Range<E>(a, POSITIVE_INFINITY, true, false);
    }

    public Range<E> lessThan(E a) {
        return new Range<E>(NEGATIVE_INFINITY, a, false, false);
    }

    public Range<E> atMost(E a) {
        return new Range<E>(NEGATIVE_INFINITY, a, false, true);
    }

    public boolean contains(E value) {
        if (this.leftIncluded &&  ((Comparable) value).compareTo(this.left) < 0) return false;
        if (!this.leftIncluded && ((Comparable) value).compareTo(this.left) == 0) return false;
        if (this.rightIncluded &&  ((Comparable) value).compareTo(this.right) > 0) return false;
        if (!this.rightIncluded && ((Comparable) value).compareTo(this.right) == 0) return false;
        return true;
    }

    public boolean encloses(Range<E> other) {
        if (((Comparable) other.left).compareTo(this.left) < 0 || ((Comparable) other.right).compareTo(this.right) > 0) return false;
        if (((Comparable) other.left).compareTo(this.left) == 0 && !this.leftIncluded && other.leftIncluded) return false;
        if (((Comparable) other.right).compareTo(this.right) == 0 && this.rightIncluded && !other.rightIncluded) return false;
        return true;
    }

    public Range<E> intersection(Range<E> connectedRange) {
        Object newLeft = null;
        boolean newLeftIncluded = false;
        if (((Comparable) this.left).compareTo(connectedRange.left) < 0) {
            newLeft = this.left;
            newLeftIncluded = this.leftIncluded;
        } else if (((Comparable) this.left).compareTo(connectedRange.left) > 0) {
            newLeft = connectedRange.left;
            newLeftIncluded = connectedRange.leftIncluded;
        } else if (this.left == connectedRange.left) {
            newLeft = this.left;
            newLeftIncluded = this.leftIncluded && connectedRange.leftIncluded;
        }

        Object newRight = null;
        boolean newRightIncluded = false;
        if (((Comparable) this.right).compareTo(connectedRange.right) > 0) {
            newRight = this.right;
            newRightIncluded = this.rightIncluded;
        } else if (((Comparable) this.right).compareTo(connectedRange.right) < 0) {
            newRight = connectedRange.right;
            newRightIncluded = connectedRange.rightIncluded;
        } else if (this.right == connectedRange.right) {
            newRight = this.right;
            newRightIncluded = this.rightIncluded && connectedRange.rightIncluded;
        }

        return new Range<E>(newLeft, newRight, newLeftIncluded, newRightIncluded);
    }

    public Range<E> span(Range<E> other) {
        Object newLeft = null;
        boolean newLeftIncluded = false;
        if (((Comparable) this.left).compareTo(other.left) > 0) {
            newLeft = this.left;
            newLeftIncluded = this.leftIncluded;
        } else if (((Comparable) this.left).compareTo(other.left) < 0) {
            newLeft = other.left;
            newLeftIncluded = other.leftIncluded;
        } else if (((Comparable) this.left).compareTo(other.left) == 0) {
            newLeft = this.left;
            newLeftIncluded = this.leftIncluded || other.leftIncluded;
        }

        Object newRight = null;
        boolean newRightIncluded = false;
        if (((Comparable) this.right).compareTo(other.right) < 0) {
            newRight = this.right;
            newRightIncluded = this.rightIncluded;
        } else if (((Comparable) this.right).compareTo(other.right) > 0) {
            newRight = other.right;
            newRightIncluded = other.rightIncluded;
        } else if (((Comparable) this.right).compareTo(other.right) == 0) {
            newRight = this.right;
            newRightIncluded = this.rightIncluded || other.rightIncluded;
        }

        return new Range<E>(newLeft, newRight, newLeftIncluded, newRightIncluded);
    }

    public boolean isEmpty() {
        return this.left.equals(this.right) && this.leftIncluded == this.rightIncluded;
    }
}
