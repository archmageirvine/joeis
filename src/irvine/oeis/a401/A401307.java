package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A401307 Triangle read by rows: T(n, k) = (2*n - k)! * [x^(n-k)] Laguerre(2*n - k, -x, -x).
 * @author Gregory Morse
 */
public class A401307 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return Z.FOUR.multiply(n).subtract(Z.TWO.multiply(k)).subtract(1).multiply(get(n - 1, k - 1)).add(Z.TWO.multiply(n).subtract(k).subtract(1).multiply(get(n - 1, k))).subtract(Z.TWO.multiply(n).subtract(k).subtract(1).square().multiply(get(n - 2, k - 2)));
  }
}
