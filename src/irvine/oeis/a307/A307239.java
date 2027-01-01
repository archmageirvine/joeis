package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A307239 Analog of Pascal's triangle, with A007947 applied to each sum.
 * @author Gregory Morse
 */
public class A307239 extends Triangle {

  /** Construct the sequence. */
  public A307239() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : Functions.RAD.z(get(n - 1, k - 1).add(get(n - 1, k)));
  }
}
