package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A272029 Least number k &gt; n such that the multiplicative and additive digital roots of k are both equal to n.
 * @author Georg Fischer
 */
public class A272029 extends FiniteSequence {

  // Sorting preserves both roots. Search positive digits in increasing order.
  private static long least(final int n, final long prefix, final int digit, final int remaining) {
    if (remaining == 0) {
      return Functions.DIGIT_SUM_ROOT.i(prefix) == n && Functions.DIGIT_PRODUCT_ROOT.i(prefix) == n ? prefix : 0;
    }
    for (int d = digit; d <= 9; ++d) {
      final long t = least(n, 10 * prefix + d, d, remaining - 1);
      if (t != 0) {
        return t;
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A272029() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 9; ++n) {
      long t = 0;
      for (int len = 2; t == 0; ++len) {
        t = least(n, 0, 1, len);
      }
      add(Z.valueOf(t));
    }
  }
}
