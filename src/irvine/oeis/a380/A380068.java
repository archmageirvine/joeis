package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A380068 G.f. A(x) satisfies 1/2 = Sum_{n=-oo..+oo} x^n * (A(x) + x^n)^(2*n-1).
 * @author Gregory Morse
 */
public class A380068 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    // Write 1/(A+1) + R = 1/2 as A = 1 + 2(A+1)R.
    Z sum = Z.ZERO;
    for (int k = -n; k <= n; ++k) {
      if (k != 0) {
        final int d = n - k;
        final int r = 2 * k - 1;
        sum = sum.add(term(d, r + 1, 1, 1, k, -1, r)).add(term(d, r, 1, 1, k, -1, r));
      }
    }
    return sum.multiply2();
  }
}
