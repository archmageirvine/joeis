package irvine.oeis.a303;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A303922 Column sums of triangle A303920.
 * @author Gregory Morse
 */
public class A303922 extends Sequence0 {

  private int mN = -1;
  private Z mPrevious = Z.ZERO;

  @Override
  public Z next() {
    ++mN;
    // At x = 1 the series is (1-y) times the sum of y^j (2-2y+y^2)^(j^2).
    Z sum = Z.ZERO;
    for (long j = 0; j <= mN; ++j) {
      final long d = mN - j;
      Z t = Z.ZERO;
      for (long i = (d + 1) / 2; i <= Math.min(d, j * j); ++i) {
        t = t.add(Binomial.binomial(j * j, i).multiply(Binomial.binomial(i, d - i)).shiftLeft(j * j + i - d));
      }
      sum = sum.signedAdd((d & 1) == 0, t);
    }
    final Z res = sum.subtract(mPrevious);
    mPrevious = sum;
    return res;
  }
}
