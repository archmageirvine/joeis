package irvine.oeis.a154;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A154646 Triangle T(n,k) with the coefficient [x^k] of the series (1-x)^(n+1) * Sum_{m&gt;=0} ((3*m+1)^n + (3*m+2)^n)*x^m in row n, column k.
 * @author Gregory Morse
 */
public class A154646 extends Triangle {

  // Coefficient of x^k in (1-x)^(n+1) times the series with terms (q*j+r)^n.
  protected static Z coefficient(final int n, final int k, final long q, final long r) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Binomial.binomial(n + 1, j).multiply(Z.valueOf(q * (k - j) + r).pow(n));
      sum = (j & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return coefficient(n, k, 3, 1).add(coefficient(n, k, 3, 2));
  }
}
