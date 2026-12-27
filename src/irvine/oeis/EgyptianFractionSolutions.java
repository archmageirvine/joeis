package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

/**
 * Fixed-length Egyptian fraction expansions in lexicographic order.
 * @author Gregory Morse
 */
public final class EgyptianFractionSolutions {

  private EgyptianFractionSolutions() {
  }

  private static void search(final List<long[]> solutions, final long[] terms, final int k, final long a, final long b, final long lo, final boolean odd) {
    final int left = terms.length - k;
    if (left == 1) {
      if (b % a == 0 && b / a >= lo && (!odd || (b / a & 1) == 1)) {
        terms[k] = b / a;
        solutions.add(terms.clone());
      }
      return;
    }
    // The next unit fraction must be strictly less than the
    // remainder a/b, but at least a/(b*left).
    long first = Math.max(lo, b / a + 1);
    if (odd) {
      first |= 1;
    }
    final long last = Math.multiplyExact(b, left) / a;
    for (long d = first; d <= last; d += odd ? 2 : 1) {
      terms[k] = d;
      search(solutions, terms, k + 1, Math.multiplyExact(a, d) - b, Math.multiplyExact(b, d), odd ? d + 2 : d, odd);
    }
  }

  /**
   * Expand a unit fraction as a sum of unit fractions.
   * @param length number of terms
   * @param denominator denominator of the target unit fraction
   * @param distinctOdd require distinct odd denominators
   * @return all solutions with nondecreasing denominators
   */
  public static List<long[]> solutions(final int length, final int denominator, final boolean distinctOdd) {
    final List<long[]> res = new ArrayList<>();
    search(res, new long[length], 0, 1, denominator, 1, distinctOdd);
    return res;
  }
}
