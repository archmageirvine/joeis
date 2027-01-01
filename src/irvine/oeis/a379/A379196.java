package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A379196 G.f. A(x) satisfies 2 = Sum_{n=-oo..+oo} x^(4*n) * (1 - x^n)^(4*n) * A(x)^n.
 * @author Gregory Morse
 */
public class A379196 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - 4 * k, k, 1, -1, k, 0, 4 * k));
    }
    return sum;
  }
}
