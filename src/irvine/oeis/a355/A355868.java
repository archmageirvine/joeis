package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A355868 G.f. A(x) satisfies: 1 = Sum_{n=-oo..+oo} (x^n - 2*x*A(x))^n.
 * @author Gregory Morse
 */
public class A355868 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      sum = sum.add(term(n + 1 - k, k, -2, 1, k - 1, -1, k));
    }
    return sum.divide2();
  }
}
