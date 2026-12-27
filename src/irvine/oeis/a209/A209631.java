package irvine.oeis.a209;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A209631 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, A(n,k) = exponential transform applied n times to identity function, evaluated at k.
 * @author Gregory Morse
 */
public class A209631 extends Triangle {

  protected Z initial(final int k) {
    return Z.valueOf(k);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return initial(k);
    }
    if (k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= k; ++j) {
      sum = sum.add(Binomial.binomial(k - 1, j - 1).multiply(get(n - k - 1 + j, j)).multiply(get(n - j, k - j)));
    }
    return sum;
  }
}
