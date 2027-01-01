package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A380065 G.f. A(x) satisfies 2 = Sum_{n=-oo..+oo} x^(2*n) * (A(x) - x^(2*n+1))^(n-1).
 * @author Gregory Morse
 */
public class A380065 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - 2 * k, k - 1, 1, -1, 2 * k + 1, -1, k - 1));
    }
    return sum;
  }
}
