package irvine.oeis.a209;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A209424 Triangle defined by g.f.: A(x,y) = exp( Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n, k)^n * y^k ), as read by rows.
 * @author Gregory Morse
 */
public class A209424 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Logarithmic derivative with respect to x.
    Z sum = Z.ZERO;
    for (int i = 1; i <= n; ++i) {
      for (int j = Math.max(0, k - n + i); j <= Math.min(i, k); ++j) {
        sum = sum.add(Binomial.binomial(i, j).pow(i).multiply(get(n - i, k - j)));
      }
    }
    return sum.divide(n);
  }
}
