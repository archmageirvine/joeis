package irvine.oeis.a159;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A159322 G.f.: A(x) = Sum_{n&gt;=0} log(1+x + 2^n*x^2)^n/n!.
 * @author Gregory Morse
 */
public class A159322 extends Sequence0 {

  private int mN = -1;

  protected Z ways(final int n, final int k) {
    return Binomial.binomial(k, n - k);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Summing the signed Stirling numbers gives binomial(2^(n-k), k).
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(ways(mN, k).multiply(Binomial.binomial(Z.ONE.shiftLeft(mN - k), k)));
    }
    return sum;
  }
}
