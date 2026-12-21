package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * Count distinct permutations of the prime indices satisfying a condition.
 * @author Gregory Morse
 */
public class PrimeFactorWords extends HeinzWords {

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param test condition on the permuted indices
   */
  protected PrimeFactorWords(final int offset, final Predicate<int[]> test) {
    super(offset, p -> new Z[] {count(p, test)});
  }

  /** Test for a strictly increasing subsequence of length three. */
  protected static boolean increasingTriple(final int[] w) {
    return CompositionRankFilter.containsPattern(w, 1, 2, 3);
  }

  private static Z count(final int[] parts, final Predicate<int[]> test) {
    final Permutation perm = new Permutation(parts);
    Z count = Z.ZERO;
    int[] w;
    while ((w = perm.next()) != null) {
      if (test.test(w)) {
        count = count.add(1);
      }
    }
    return count;
  }

  /** Test for either orientation of an alternating word. */
  protected static boolean alternating(final int[] w, final boolean strict) {
    int direction = 0;
    for (int k = 1; k < w.length; ++k) {
      final int cmp = Integer.compare(w[k], w[k - 1]);
      if (cmp == 0) {
        if (strict) {
          return false;
        }
        direction = -direction;
      } else if (direction == cmp) {
        return false;
      } else {
        direction = cmp;
      }
    }
    return true;
  }
}
