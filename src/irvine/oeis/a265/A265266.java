package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A265266 G.f. A(x) satisfies: A(x) = Sum_{n=-oo..+oo} x^n * (A(x) - x^n)^(2*n).
 * @author Gregory Morse
 */
public class A265266 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - k, 2 * k, 1, -1, k, -1, 2 * k));
    }
    return sum;
  }
}
