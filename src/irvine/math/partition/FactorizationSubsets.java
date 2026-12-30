package irvine.math.partition;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Statistics of distinct submultisets of an unordered factorization.
 * @author Gregory Morse
 */
public final class FactorizationSubsets {

  private FactorizationSubsets() {
  }

  private static void products(final List<Z> parts, final int start, final Z product, final Map<Z, Integer> counts) {
    counts.merge(product, 1, Integer::sum);
    for (int i = start; i < parts.size(); ++i) {
      if (i == start || !parts.get(i).equals(parts.get(i - 1))) {
        products(parts, i + 1, product.multiply(parts.get(i)), counts);
      }
    }
  }

  /**
   * Sum the number of selected subset products over all factorizations.
   * @param n number to factor
   * @param unique count products occurring once (including one), rather than all distinct products above one
   * @return total number of products
   */
  public static Z products(final Z n, final boolean unique) {
    return FactorizationProfile.sum(n, parts -> {
      final Map<Z, Integer> counts = new HashMap<>();
      products(parts, 0, Z.ONE, counts);
      return Z.valueOf(unique ? counts.values().stream().filter(c -> c == 1).count() : counts.size() - 1);
    });
  }

  private static boolean distinct(final List<Z> parts, final int start, final Z sum, final int size, final boolean mean, final Set<Q> seen) {
    for (int i = start; i < parts.size(); ++i) {
      if (i == start || !parts.get(i).equals(parts.get(i - 1))) {
        final Z next = sum.add(parts.get(i));
        if (!seen.add(new Q(next, Z.valueOf(mean ? size + 1 : 1))) || !distinct(parts, i + 1, next, size + 1, mean, seen)) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Count factorizations whose distinct nonempty submultisets have different sums or means.
   * @param n number to factor
   * @param mean test means rather than sums
   * @return number of factorizations
   */
  public static Z distinct(final Z n, final boolean mean) {
    return FactorizationProfile.sum(n, parts -> distinct(parts, 0, Z.ZERO, 0, mean, new HashSet<>()) ? Z.ONE : Z.ZERO);
  }
}
