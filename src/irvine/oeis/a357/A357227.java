package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357227 a(n) = coefficient of x^n, n &gt;= 0, in A(x) such that: 1 = Sum_{n=-oo..+oo} x^n * (2*A(x) - x^n)^(n-1).
 * @author Gregory Morse
 */
public class A357227 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      if (k == 0) {
        continue;
      }
      sum = sum.add(term(n - k, k, 2, -1, k, -1, k - 1).multiply2().subtract(term(n - k, k - 1, 2, -1, k, -1, k - 1)));
    }
    return sum.divide2();
  }
}
