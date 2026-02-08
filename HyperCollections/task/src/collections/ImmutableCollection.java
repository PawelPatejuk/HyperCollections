package collections;

import java.util.Collections;
import java.util.List;

public final class ImmutableCollection<T> {
  private final List<T> l;

  private ImmutableCollection(List<T> l) {
      this.l = l;
    }

    public static <T> ImmutableCollection<T> of() {
      return new ImmutableCollection<T>(Collections.emptyList());
  }

  @SafeVarargs
  public static <T> ImmutableCollection<T> of(T... elements) {
    for (T e : elements) {
      if (e == null) {
        throw new NullPointerException("The value is null");
      }
    }
    return new ImmutableCollection<T>(List.of(elements));
  }

  public boolean contains (T element) {
    for (T e : l) {
      if (e.equals(element)) {
        return true;
      }
    }
    return false;
  }

  public int size() {
    return this.l == null ? 0 : this.l.size();
  }

  public boolean isEmpty() {
    return this.size() == 0;
  }
}
