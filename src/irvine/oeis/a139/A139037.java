package irvine.oeis.a139;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A139037 Triangular sequence of coefficients of T_n(2^n*x) where T_n is the n-th Chebyshev polynomial.
 * @author Gregory Morse
 */
public class A139037 extends BaseTriangle {
  private final ChebyshevPolynomials mPolynomials = new ChebyshevPolynomials(1);

  /** Construct the sequence. */
  public A139037() {
    super(1, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mPolynomials.getValue(n).coeff(k).shiftLeft((long) n * k);
  }
}
