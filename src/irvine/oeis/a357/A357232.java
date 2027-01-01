package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357232 a(n) = coefficient of x^n, n &gt;= 0, in A(x) such that: 2 = Sum_{n=-oo..+oo} (-1)^n * x^n * (2*A(x) + x^n)^(2*n+1).
 * @author Gregory Morse
 */
public class A357232 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, term(n - k, 2 * k + 1, 2, 1, k, -1, 2 * k + 1));
    }
    return sum.divide2();
  }
}
