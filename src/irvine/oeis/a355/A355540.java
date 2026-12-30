package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A355540
 * @author Gregory Morse
 */
public class A355540 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k).subtract(get(n - 1, k - 1).multiply(Functions.FACTORIAL.z(n - 1)));
  }
}
