package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A361779 Expansion of g.f. A(x) satisfying 1/x = Sum_{n=-oo..+oo} x^n * (x^(2*n) - (-1)^n*A(x))^(n+1).
 * @author Gregory Morse
 */
public class A361779 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - k, k + 1, (k & 1) == 0 ? -1 : 1, 1, 2 * k, -1, k + 1));
    }
    return sum;
  }
}
