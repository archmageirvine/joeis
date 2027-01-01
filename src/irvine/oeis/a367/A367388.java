package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A367388 Expansion of g.f. A(x) satisfying 1/x = Sum_{n=-oo..+oo} x^n * A(x)^n * (A(x)^n + x^n)^(n+1).
 * @author Gregory Morse
 */
public class A367388 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - 1 - k, k * (k + 2), 1, 1, k, -k, k + 1));
    }
    return sum;
  }
}
