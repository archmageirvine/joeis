package irvine.oeis.a265;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A265312 Square array read by ascending antidiagonals, Bell numbers iterated by the Bell transform.
 * @author Gregory Morse
 */
public class A265312 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k || k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= k; ++j) {
      sum = sum.add(Binomial.binomial(k - 1, j - 1).multiply(get(n - k + j - 2, j - 1)).multiply(get(n - j, k - j)));
    }
    return sum;
  }
}
