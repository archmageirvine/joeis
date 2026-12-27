package irvine.oeis.a342;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008289;

/**
 * A342343 Number of strict compositions of n with alternating parts strictly decreasing.
 * @author Gregory Morse
 */
public class A342343 extends Sequence0 {

  private final A008289 mDistinct = new A008289();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (long k = 1; k * (k + 1) / 2 <= mN; ++k) {
      sum = sum.add(mDistinct.a(mN, k).multiply(Binomial.binomial(k, k / 2)));
    }
    return sum;
  }
}
