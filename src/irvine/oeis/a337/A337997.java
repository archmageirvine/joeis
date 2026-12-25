package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A337997 Triangle read by rows, generalized Eulerian polynomials evaluated at x = 1.
 * @author Gregory Morse
 */
public class A337997 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return Functions.FACTORIAL.z(n).multiply(Z.valueOf(k).pow(n));
  }
}
