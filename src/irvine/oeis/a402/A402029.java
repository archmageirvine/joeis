package irvine.oeis.a402;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A402029 Triangle read by rows: Sprugnoli array ( (1 - 2*x + 3*x^2)/(1 + 12*x^2 + 15*x^4), x/(1 - 2*x + 3*x^2), x/(1 + 12*x^2 + 15*x^4) ).
 * @author Gregory Morse
 */
public class A402029 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    final Z numerator;
    if (k == 0) {
      numerator = Polynomial.create(1, -2, 3).coeff(n);
    } else if (k == 1) {
      numerator = n == 1 ? Z.ONE : Z.ZERO;
    } else {
      numerator = get(n - 2, k - 2);
    }
    return numerator.subtract(get(n - 2, k).multiply(12)).subtract(get(n - 4, k).multiply(15));
  }
}
