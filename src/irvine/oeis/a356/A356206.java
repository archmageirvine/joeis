package irvine.oeis.a356;

import irvine.math.polynomial.LegendreP;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A356206 T(n,k) are the denominators of the coefficients of the Legendre polynomials of degree n, with increasing exponents, where T(n,k) is a triangle read by rows.
 * @author Gregory Morse
 */
public class A356206 extends Triangle {
  private final LegendreP mPolynomials = new LegendreP();

  @Override
  protected Z compute(final int n, final int k) {
    return mPolynomials.c(n, k).den();
  }
}
