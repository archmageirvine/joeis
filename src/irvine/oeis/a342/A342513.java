package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A342513 Number of integer partitions of n with weakly decreasing first quotients.
 * @author Gregory Morse
 */
public class A342513 extends Sequence0 {

  private int mN = -1;

  private Z count(final int n, final int prev, final int max) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= Math.min(n, max); ++k) {
      // The next quotient must not exceed k / prev.
      sum = sum.add(count(n - k, k, prev == 0 ? k : (int) ((long) k * k / prev)));
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN, 0, mN);
  }
}
