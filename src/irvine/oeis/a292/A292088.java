package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A292088 G.f. A(x) satisfies: 2 = Sum_{n=-oo..+oo} x^n * A(x)^n * (A(x)^n + x^n)^n.
 * @author Gregory Morse
 */
public class A292088 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - k, k * (k + 1), 1, 1, k, -k, k));
    }
    return sum;
  }
}
