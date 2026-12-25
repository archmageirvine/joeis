package irvine.oeis.a376;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A376923 T(n, k) = T(n - 1, k) + 2^(n - 1)*T(n - 2, k - 1), if k &gt; 0 and T(n, 0) = 2^n.
 * @author Gregory Morse
 */
public class A376923 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ONE.shiftLeft(n);
    }
    return new Q(get(n - 1, k)).add(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(1).longValueExact()).multiply(get(n - 2, k - 1))).toZ();
  }
}
