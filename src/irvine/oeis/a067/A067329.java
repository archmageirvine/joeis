package irvine.oeis.a067;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a064.A064340;
import irvine.oeis.triangle.Triangle;

/**
 * A067329 Triangle of coefficients of polynomials used for g.f.s of columns of A067304.
 * @author Gregory Morse
 */
public class A067329 extends Triangle {

  private static final int[] COEFF = {3, 7, 5, 1}; // (3+y)(1+y)^2
  private final DirectSequence mA = DirectSequence.create(new A064340());

  @Override
  protected Z compute(final int n, final int k) {
    if (n <= 1) {
      return n == 1 && k == 0 ? Z.THREE : Z.ONE;
    }
    // With A the g.f. of A064340, consecutive columns satisfy
    // x*C_n = C_(n-1) - a(n-1)*A. Substitute x = (y-1)/(4*y^2)
    // and compare coefficients of (1-y)*p_n(y).
    final Z t = k < COEFF.length ? mA.a(n - 1).shiftRight(2 * ((n - 1) / 2)).multiply(COEFF[k]) : Z.ZERO;
    return get(n, k - 1).add(t).subtract(get(n - 1, k - 2).shiftLeft((n & 1) == 0 ? 2 : 0));
  }
}
