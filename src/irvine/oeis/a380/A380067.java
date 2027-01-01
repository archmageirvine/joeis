package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A380067 G.f. A(x) satisfies 0 = Sum_{n=-oo..+oo} (-x)^n * (A(x) - (-x)^n)^(3*n+1).
 * @author Gregory Morse
 */
public class A380067 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, term(n - k, 3 * k + 1, 1, (k & 1) == 0 ? -1 : 1, k, -1, 3 * k + 1));
    }
    return sum;
  }
}
