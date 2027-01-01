package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359673 a(n) = coefficient of x^n in A(x) where 1 = Sum_{n=-oo..+oo} (2*x + (-x)^n*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A359673 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n + 1; ++k) {
      sum = sum.add(term(n + 1 - k, 0, 2, (k & 1) == 0 ? 1 : -1, k - 1, k, k));
    }
    return sum.divide2();
  }
}
