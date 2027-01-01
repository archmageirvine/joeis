package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357546 a(n) = coefficient of x^n, n &gt;= 0, in A(x) such that: 2 = Sum_{n=-oo..+oo} x^(2*n) * (1 - x^n)^(2*n) * A(x)^n.
 * @author Gregory Morse
 */
public class A357546 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.add(term(n - 2 * k, k, 1, -1, k, 0, 2 * k));
    }
    return sum;
  }
}
