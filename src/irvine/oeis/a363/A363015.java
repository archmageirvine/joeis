package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A363015 Expansion of g.f. A(x) satisfying 3 = Sum_{n=-oo..+oo} x^n * A(x)^n * (1 + x^n)^(2*n+1).
 * @author Gregory Morse
 */
public class A363015 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - k, k, 1, 1, k, 0, 2 * k + 1));
    }
    return sum;
  }
}
