package randoop.reflection;

import java.util.SortedSet;

/** Created by bjkeller on 10/27/16. */
@SuppressWarnings("PMD.LooseCoupling") // the parameter types are the subject of a test
public class SetUtility {
  public static <E> SortedSet<E> transform(OrderedSet<E> set) {
    return set;
  }

  public static <E> SortedSet<E> upperSet(OrderedSet<E> set, E minValue) {
    return set;
  }
}
