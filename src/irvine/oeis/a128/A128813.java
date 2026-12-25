package irvine.oeis.a128;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A128813 Triangle of coefficients of (x+1)*(x+3)*(x+6)*...*(x+n(n+1)/2).
 * @author Gregory Morse
 */
public class A128813 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 1) {
      return Z.ONE;
    }
    return new Q(Z.valueOf(n).add(1).multiply(n), 2).multiply(get(n - 1, k - 1)).add(get(n - 1, k)).toZ();
  }
}
