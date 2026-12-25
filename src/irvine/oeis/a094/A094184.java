package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A094184 Triangle read by rows in which each term equals the entry above minus the entry left plus twice the entry left-above.
 * @author Gregory Morse
 */
public class A094184 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    return get(n - 1, k).subtract(get(n, k - 1)).add(get(n - 1, k - 1).multiply(2));
  }
}
