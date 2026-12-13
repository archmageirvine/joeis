package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A113072 Tridiagonal matrix associated with coordination sequences.
 * @author Gregory Morse
 */
public class A113072 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == k || n == k + 2 ? Z.valueOf(k + 1) : n == k + 1 ? Z.valueOf(2L * (k + 1)) : Z.ZERO;
  }
}
