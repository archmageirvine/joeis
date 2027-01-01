package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A354646 G.f. A(x) satisfies: 1 = Sum_{n=-oo..+oo} (x + x^n)^n * (-2*A(x))^(n*(n-1)/2).
 * @author Gregory Morse
 */
public class A354646 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      final int p = k * (k - 1) / 2;
      sum = sum.signedAdd((p & 1) == 0, term(n + 1 - k, p, 1, 1, k - 1, 0, k).shiftLeft(p));
    }
    return sum.divide2();
  }
}
