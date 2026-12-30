package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A305008 Triangle read by rows of coefficients for functions and generating functions for the number of achiral color patterns (set partitions) for a row or loop of varying length using exactly n colors (sets).
 * @author Gregory Morse
 */
public class A305008 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 2, k)).subtract(get(n - 2, k - 2).multiply(n - 1));
  }
}
