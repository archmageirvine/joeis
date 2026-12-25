package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A143398 Triangle T(n,k) = number of forests of labeled rooted trees of height at most 1, with n labels, where each root contains k labels, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143398 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z total = Z.ZERO;
    final Z f = Functions.FACTORIAL.z(n);
    final Z block = Functions.FACTORIAL.z(k);
    for (int j = 1; j <= n / k; ++j) {
      final int leaves = n - k * j;
      final Z denominator = Functions.FACTORIAL.z(leaves).multiply(Functions.FACTORIAL.z(j)).multiply(block.pow(j));
      total = total.add(f.divide(denominator).multiply(Z.valueOf(j).pow(leaves)));
    }
    return total;
  }
}
