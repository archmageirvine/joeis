package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A355540 Triangle read by rows. Row n gives the coefficients of Product_{k=0..n} (x - k!) expanded in decreasing powers of x, with row 0 = {1}.
 * @author Gregory Morse
 */
public class A355540 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k).subtract(get(n - 1, k - 1).multiply(Functions.FACTORIAL.z(n - 1)));
  }
}
