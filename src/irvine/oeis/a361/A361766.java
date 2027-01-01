package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A361766 Expansion of g.f. A(x) satisfying 0 = Sum_{n=-oo..+oo} x^n * (1 - x^n/A(-x))^(n+2).
 * @author Gregory Morse
 */
public class A361766 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 3; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, term(n - 2 - k, 0, 1, (k & 1) == 0 ? -1 : 1, k, -1, k + 2));
    }
    return sum;
  }
}
