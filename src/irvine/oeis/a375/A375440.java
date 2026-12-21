package irvine.oeis.a375;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitPowerSeries;

/**
 * A375440 Expansion of g.f. A(x) satisfying 0 = Sum_{k=0..n} (-1)^k * binomial(2*n, 2*k) * ([x^k] A(x)^n) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375440 extends ImplicitPowerSeries {

  protected Z weight(final int n, final int k) {
    return Binomial.binomial(2L * n, 2L * k);
  }

  @Override
  protected Z solve(final int n) {
    // All weights on the diagonal are 1. The missing term of A^n is n*a(n).
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      final Z term = weight(n, k).multiply(power(k, n));
      sum = ((n - k) & 1) == 0 ? sum.subtract(term) : sum.add(term);
    }
    return sum.divide(n);
  }
}
