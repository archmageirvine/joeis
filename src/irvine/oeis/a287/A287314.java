package irvine.oeis.a287;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a350.A350462;
import irvine.oeis.triangle.Triangle;

/**
 * A287314 Triangle read by rows, the coefficients of the polynomials generating the columns of A287316.
 * @author Gregory Morse
 */
public class A287314 extends Triangle {

  private final A350462 mBell = new A350462();

  @Override
  protected Z compute(final int n, final int k) {
    // Expand each falling factorial in the power basis.
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      sum = sum.add(mBell.get(n, j).multiply(Functions.STIRLING1.z(j, k)));
    }
    return sum.divide(Binomial.binomial(2L * n, n));
  }
}
