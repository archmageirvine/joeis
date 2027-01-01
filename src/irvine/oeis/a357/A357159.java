package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357159 a(n) = coefficient of x^n in the power series A(x) such that: 0 = Sum_{n=-oo..+oo, n&lt;&gt;0} n * x^n * (1 - x^n)^(n-1) * A(x)^n, starting with a(0) = -1.
 * @author Gregory Morse
 */
public class A357159 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    // Use the unit series -A; the terms at k = 1 and -1 give slope -2.
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      if (k != 0) {
        sum = sum.signedAdd((k & 1) == 0, term(n + 1 - k, k, 1, -1, k, 0, k - 1).multiply(k));
      }
    }
    return sum.divide2();
  }

  @Override
  public Z next() {
    return super.next().negate();
  }
}
