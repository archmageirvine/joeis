package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A126222 Triangle read by rows: T(n,k) is the number of 2-Motzkin paths (i.e., Motzkin paths with blue and red level steps) without red level steps on the x-axis, having length n and k level steps (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A126222 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (((n - k) & 1) != 0) {
      return Z.ZERO;
    }
    // Extract the coefficient of x^n t^k in C(xt + x^2 - x^2 t^2).
    final int d = (n - k) / 2;
    Z sum = Z.ZERO;
    for (int j = 0; 2 * j <= k; ++j) {
      final int m = d + k - j;
      final Z term = Functions.CATALAN.z(m).multiply(Binomial.binomial(m, d)).multiply(Binomial.binomial(m - d, j));
      sum = (j & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }
}
