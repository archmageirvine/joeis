package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A111595 Triangle of coefficients of square of Hermite polynomials divided by 2^n with argument sqrt(x/2).
 * @author Gregory Morse
 */
public class A111595 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : (n & 1) == 0 ? get(n - 2, 0).multiply((long) (n - 1) * (n - 1)) : Z.ZERO;
    }
    // The column e.g.f.s satisfy k*(1+x)*F_k(x) = x*F_{k-1}(x).
    return get(n - 1, k - 1).multiply(n).divide(k).subtract(get(n - 1, k).multiply(n));
  }
}
