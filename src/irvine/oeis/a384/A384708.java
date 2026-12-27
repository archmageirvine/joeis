package irvine.oeis.a384;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A384708 a(n) is the smallest integer k such that k is the sum of exactly n distinct permutations of k, all having the same number of digits as k.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A384708 extends FiniteSequence {

  private static boolean is(final List<Integer> terms, final int start, final int sum, final int n) {
    for (int j = start; j <= terms.size() - n; ++j) {
      final int t = terms.get(j);
      if (n * t > sum) {
        break;
      }
      if (n == 1 ? sum == t : is(terms, j + 1, sum - t, n - 1)) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A384708() {
    super(1, FINITE, new Z[0]);
    // Ten numbers of the same length always sum to a longer number.
    final int[] first = new int[10];
    first[1] = 1;
    int missing = 8;
    final Map<Long, List<Integer>> groups = new HashMap<>();
    for (int k = 1; missing != 0; ++k) {
      // Four bits per digit count. Only smaller values with identical digits are candidates.
      long signature = 0;
      for (int m = k; m > 0; m /= 10) {
        signature += 1L << (4 * (m % 10));
      }
      final List<Integer> candidates = groups.computeIfAbsent(signature, key -> new ArrayList<>());
      for (int n = 2; n < first.length && n <= candidates.size() && n * candidates.get(0) <= k; ++n) {
        if (first[n] == 0 && (n - 1) * k % 9 == 0 && is(candidates, 0, k, n)) {
          first[n] = k;
          --missing;
        }
      }
      candidates.add(k);
    }
    for (int n = 1; n < first.length; ++n) {
      add(Z.valueOf(first[n]));
    }
  }
}
