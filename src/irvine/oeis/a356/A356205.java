package irvine.oeis.a356;

import irvine.math.polynomial.LegendreP;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A356205 T(n,k) are the numerators of the coefficients of the Legendre polynomials of degree n, with increasing exponents, where T(n,k) is a triangle read by rows.
 * @author Gregory Morse
 */
public class A356205 extends Triangle {
  private final LegendreP mPolynomials = new LegendreP();

  @Override
  protected Z compute(final int n, final int k) {
    return mPolynomials.c(n, k).num();
  }
}
