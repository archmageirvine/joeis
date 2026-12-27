package irvine.oeis.a287;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a350.A350462;
import irvine.oeis.triangle.Triangle;

/**
 * A287315 Triangle read by rows, (Sum_{k=0..n} T[n,k]*x^k) / (1-x)^(n+1) are generating functions of the columns of A287316.
 * @author Gregory Morse
 */
public class A287315 extends Triangle {

  private final A350462 mBell = new A350462();

  @Override
  protected Z compute(final int n, final int k) {
    // The generating function of x falling j is j! t^j / (1-t)^(j+1).
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = mBell.get(n, j).multiply(Functions.FACTORIAL.z(j)).multiply(Binomial.binomial(n - j, k - j));
      sum = sum.signedAdd(((k - j) & 1) == 0, term);
    }
    return sum.divide(Binomial.binomial(2L * n, n));
  }
}
