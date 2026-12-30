package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A349226
 * @author Gregory Morse
 */
public class A349226 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k).subtract(get(n - 1, k - 1).multiply(Z.valueOf(n - 1).pow(n - 1)));
  }
}
