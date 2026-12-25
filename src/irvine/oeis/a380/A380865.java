package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A380865 Triangle read by rows: T(n, k) = 2^(2*n)*JacobiP(n - k, k, -1/2 - n, -1).
 * @author Gregory Morse
 */
public class A380865 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n));
    }
    if (k == n) {
      return Z.FOUR.pow(n);
    }
    return get(n - 1, k - 1).add(get(n - 1, k)).multiply(4);
  }
}
