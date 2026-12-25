package irvine.oeis.a337;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A337996 Triangle read by rows, generalized Eulerian polynomials evaluated at x = -1.
 * @author Gregory Morse
 */
public class A337996 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int m = 0; m <= n; ++m) {
      for (int j = 0; j <= n + 1; ++j) {
        final Z w = Z.valueOf((long) k * (m - j) + 1);
        final Z term = Binomial.binomial(n + 1, j).multiply(w.pow(n)).multiply(w.signum());
        sum = ((m + j) & 1) == 0 ? sum.add(term) : sum.subtract(term);
      }
    }
    return sum.divide2();
  }
}
