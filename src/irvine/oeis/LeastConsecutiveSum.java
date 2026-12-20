package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * Least value with a given number of representations as consecutive sums.
 * @author Gregory Morse
 */
public final class LeastConsecutiveSum {

  private LeastConsecutiveSum() { }

  /**
   * Merge the increasing sums ending at each term, extending to the left.
   * @param source strictly increasing positive sequence
   * @param ways required number of representations
   * @param member require a term of the source and at least this many nonsingleton representations
   * @return least qualifying sum
   */
  public static Z least(final Sequence source, final long ways, final boolean member) {
    final List<Z> terms = new ArrayList<>();
    final TreeMap<Z, List<Integer>> sums = new TreeMap<>();
    Z next = source.next();
    while (true) {
      final boolean singleton = sums.isEmpty() || next.compareTo(sums.firstKey()) <= 0;
      if (singleton) {
        sums.computeIfAbsent(next, k -> new ArrayList<>()).add(terms.size());
        terms.add(next);
        next = source.next();
      }
      final Map.Entry<Z, List<Integer>> e = sums.pollFirstEntry();
      final int count = e.getValue().size();
      if (member ? singleton && count - 1 >= ways : count == ways) {
        return e.getKey();
      }
      for (final int start : e.getValue()) {
        if (start > 0) {
          sums.computeIfAbsent(e.getKey().add(terms.get(start - 1)), k -> new ArrayList<>()).add(start - 1);
        }
      }
    }
  }
}
