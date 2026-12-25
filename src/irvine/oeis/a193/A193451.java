package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A193451 Triangle of a binomial convolution sum related to Jacobsthal numbers.
 * @author Gregory Morse
 */
public class A193451 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    Z total = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      total = total.add(Binomial.binomial(n - k + j, j).multiply(((j + k) & 1) == 0 ? j + k : -j - k));
    }
    return total;
  }
}
