package irvine.oeis.a382;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A382881 Inverse of the extended valuation triangle.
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
