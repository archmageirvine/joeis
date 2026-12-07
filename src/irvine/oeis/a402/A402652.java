package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402652 Numbers m having two different unordered factorizations m = a_1*...*a_k = b_1*...*b_k into positive integers with a_1+...+a_k = b_1+...+b_k, for some k.
 * @author Sean A. Irvine
 */
public class A402652 extends Sequence1 {

  private int mN = 0;

  /**
   * Recursively enumerate nondecreasing multiplicative partitions.
   * @param n remaining product
   * @param min minimum allowed next factor
   * @param sum sum of (factor - 1) so far
   * @param sums sums already encountered
   * @return true if a duplicate sum is found
   */
  private boolean search(final int n, final int min, final int sum, final Set<Integer> sums) {
    if (n == 1) {
      return !sums.add(sum);
    }
    // Choose a non-final factor.
    for (int d = min; (long) d * d <= n; ++d) {
      if (n % d == 0) {
        if (search(n / d, d, sum + d - 1, sums)) {
          return true;
        }
      }
    }
    // The remaining factor must be the final factor.
    return n >= min && !sums.add(sum + n - 1);
  }

  private boolean is(final int n) {
    return search(n, 2, 0, new HashSet<>());
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (is(mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
