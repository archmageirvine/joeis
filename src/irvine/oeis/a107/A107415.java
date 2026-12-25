package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A107415 Triangle, read by rows: T(0,0) = 1; T(n,k) = n!*T(n-1,k) - T(n-1,k-1).
 * @author Gregory Morse
 */
public class A107415 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return Functions.FACTORIAL.z(n).multiply(get(n - 1, k)).subtract(get(n - 1, k - 1));
  }
}
