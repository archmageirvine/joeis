package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A383565 G.f. A(x) satisfies 1 = Sum{n=-oo..+oo} (2*x*A(x)^(n-2) - x^n)^n.
 * @author Gregory Morse
 */
public class A383565 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      sum = sum.add(term(n + 1 - k, k * (k - 2), 2, -1, k - 1, 2 - k, k));
    }
    return sum.divide2();
  }
}
