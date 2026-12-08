package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A382944 Extended valuation triangle.
 * @author Gregory Morse
 */
public class A382944 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    return k == 1 ? Z.ONE : Functions.VALUATION.z(n, k);
  }
}
