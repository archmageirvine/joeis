package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A363141 Expansion of g.f. A(x) satisfying 1/x = Sum_{n=-oo..+oo} x^n * (A(x) - x^n)^(n-1), with a(0) = 1, a(1) = 1.
 * @author Gregory Morse
 */
public class A363141 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    if (n == 1) {
      return Z.ONE;
    }
    // Isolate 1/(A-1) and multiply through by x(A-1).
    Z sum = Z.ZERO;
    for (int k = -n; k < n; ++k) {
      if (k != 0) {
        sum = sum.add(term(n - 1 - k, k, 1, -1, k, -1, k - 1))
          .subtract(term(n - 1 - k, k - 1, 1, -1, k, -1, k - 1));
      }
    }
    return sum;
  }
}
