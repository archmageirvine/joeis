package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.CatalanThetaCoefficients;

/**
 * A299042 G.f.: Sum_{n&gt;=0} x^(n^2) * C(x^n)^n, where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A299042 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (long k = 1; k <= mN / k; ++k) {
      if (mN % k == 0) {
        sum = sum.add(CatalanThetaCoefficients.power(mN / k - k, k));
      }
    }
    return sum;
  }
}
