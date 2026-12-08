package irvine.oeis.a382;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A382881 Triangle read by rows: T(n, k) = -Sum_{d|n, d&lt;n} V(n, d)*T(d, k) for k &gt;= 1, T(n, 0) = 0^n, T(n, n) = 1, where V(n, d) = 1 if d = 1 otherwise valuation(n, d).
 * @author Gregory Morse
 */
public class A382881 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    if (k == n) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ZERO;
    }
    Z result = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int j = d.intValueExact();
      if (j >= k && j < n) {
        result = result.subtract(get(j, k).multiply(j == 1 ? 1 : Functions.VALUATION.i(n, j)));
      }
    }
    return result;
  }
}
