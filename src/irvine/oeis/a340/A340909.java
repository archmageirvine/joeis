package irvine.oeis.a340;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A340909 E.g.f.: Sum_{n&gt;=0} x^n * exp( x*exp(n*x) ) / n!.
 * @author Gregory Morse
 */
public class A340909 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int m = 0; m <= mN; ++m) {
      Z inner = Z.ZERO;
      for (int k = 0; k <= mN - m; ++k) {
        inner = inner.add(Binomial.binomial(mN - m, k).multiply(Z.valueOf((long) m * k).pow(mN - m - k)));
      }
      sum = sum.add(Binomial.binomial(mN, m).multiply(inner));
    }
    return sum;
  }
}
