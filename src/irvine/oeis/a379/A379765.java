package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A379765 G.f. A(x) satisfies 1/2 = Sum_{n=-oo..+oo} (-1)^n * x^(2*n) * (A(x) + (-x)^n)^(2*n-1).
 * @author Gregory Morse
 */
public class A379765 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    // Write 1/(A+1) + R = 1/2 as A = 1 + 2(A+1)R.
    Z sum = Z.ZERO;
    for (int k = -n; k <= n; ++k) {
      if (k != 0) {
        final int d = n - 2 * k;
        final int r = 2 * k - 1;
        final int s = (k & 1) == 0 ? 1 : -1;
        sum = sum.signedAdd(s > 0, term(d, r + 1, 1, s, k, -1, r).add(term(d, r, 1, s, k, -1, r)));
      }
    }
    return sum.multiply2();
  }
}
