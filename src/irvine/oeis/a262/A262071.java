package irvine.oeis.a262;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A262071 Number T(n,k) of ordered partitions of an n-set with nondecreasing block sizes and maximal block size equal to k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A262071 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // Remove the final k-set; the remaining blocks have size at most k.
    Z sum = Z.ZERO;
    for (int j = 0; j <= Math.min(k, n - k); ++j) {
      sum = sum.add(get(n - k, j));
    }
    return Binomial.binomial(n, k).multiply(sum);
  }
}
