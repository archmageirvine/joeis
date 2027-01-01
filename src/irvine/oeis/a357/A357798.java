package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357798 a(n) = coefficient of x^n in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} x^(n+1) * (2 - x^(n+1))^n * A(x)^n.
 * @author Gregory Morse
 */
public class A357798 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = power(n, -1);
    for (int k = -n - 1; k <= n; ++k) {
      if (k == -1) {
        continue;
      }
      sum = sum.add(term(n - k - 1, k, 2, -1, k + 1, 0, k));
    }
    return sum;
  }
}
