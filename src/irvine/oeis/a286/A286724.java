package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A286724 Triangle read by rows. A generalization of unsigned Lah numbers, called L[2,1].
 * @author Gregory Morse
 */
public class A286724 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return get(n - 1, k - 1).add(Z.TWO.multiply(n).subtract(1).multiply(2).multiply(get(n - 1, k))).subtract(Z.valueOf(n).subtract(1).pow(2).multiply(4).multiply(get(n - 2, k)));
  }
}
