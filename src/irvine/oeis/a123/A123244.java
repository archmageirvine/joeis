package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A123244 Triangle read by rows: coefficients of expansion in powers of x of the polynomials defined by p(n, x) = (2*n - 1)*p(n - 1, x) + (n - 1)^2*x^2*p(n - 2, x).
 * @author Gregory Morse
 */
public class A123244 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 1) {
      return Z.ONE;
    }
    return Z.TWO.multiply(n).subtract(1).multiply(get(n - 1, k)).add(Z.valueOf(n).subtract(1).square().multiply(get(n - 2, k - 2)));
  }
}
