package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A158497 Triangle T(n,k) formed by the coordination sequences and the number of leaves for trees.
 * @author Gregory Morse
 */
public class A158497 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : Z.valueOf(n - 1).pow(k - 1).multiply(n);
  }
}
