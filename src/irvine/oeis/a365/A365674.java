package irvine.oeis.a365;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A365674 Triangle read by rows. T(n, k) = ((n - k + 1)*(n - k + 2)/2) * T(n, k - 1) + T(n - 1, k) for 0 &lt; k &lt; n, T(n, 0) = 1 and T(n, n) = T(n, n - 1) for n &gt; 0.
 * @author Gregory Morse
 */
public class A365674 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    return new Q(Z.valueOf(n).subtract(k).add(1).multiply(Z.valueOf(n).subtract(k).add(2)), 2).multiply(get(n, k - 1)).add(get(n - 1, k)).toZ();
  }
}
