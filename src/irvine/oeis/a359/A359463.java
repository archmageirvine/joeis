package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359463 Coefficient a(n) of x^n in power series A(x), n &gt;= 0, such that A(x) = Sum_{n=-oo..+oo} (-x*A(x))^n * (1 - (-x*A(x))^(n-1))^n.
 * @author Gregory Morse
 */
public class A359463 extends BilateralCoefficientSequence {

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, term(n - k, k, 1, (k & 1) == 0 ? 1 : -1, k - 1, k - 1, k));
    }
    return sum;
  }
}
