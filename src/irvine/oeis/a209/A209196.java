package irvine.oeis.a209;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A209196 Triangle defined by g.f. A(x,y) = exp( Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n^2, n*k) * y^k ), as read by rows.
 * @author Gregory Morse
 */
public class A209196 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Differentiate the exponential generating expression with respect to x.
    Z result = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      for (int i = Math.max(0, k - (n - j)); i <= Math.min(k, j); ++i) {
        result = result.add(Binomial.binomial((long) j * j, (long) j * i).multiply(get(n - j, k - i)));
      }
    }
    return result.divide(n);
  }
}
