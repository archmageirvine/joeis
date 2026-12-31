package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A349226 Triangle read by rows. Row n gives the coefficients of Product_{k=0..n} (x - k^k) expanded in decreasing powers of x, with row 0 = {1}.
 * @author Gregory Morse
 */
public class A349226 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k).subtract(get(n - 1, k - 1).multiply(Z.valueOf(n - 1).pow(n - 1)));
  }
}
