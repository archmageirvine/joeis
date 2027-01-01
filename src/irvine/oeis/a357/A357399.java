package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357399 Coefficients of x^n, n &gt;= 0, in A(x) such that: x = Sum_{n=-oo..+oo} (-x)^n * (1 - (-x)^n)^n * A(x)^n.
 * @author Gregory Morse
 */
public class A357399 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      final boolean odd = (k & 1) != 0;
      sum = sum.signedAdd(odd, term(n - k, k, 1, odd ? 1 : -1, k, 0, k));
    }
    return sum;
  }
}
