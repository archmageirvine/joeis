package irvine.oeis.a123;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A123583 Triangle read by rows: T(n, k) is the coefficient of x^k in the polynomial 1 - T_n(x)^2, where T_n(x) is the n-th Chebyshev polynomial of the first kind.
 * @author Gregory Morse
 */
public class A123583 extends BaseTriangle {
  private final ChebyshevPolynomials mPolynomials = new ChebyshevPolynomials(1);

  /** Construct the sequence. */
  public A123583() {
    super(0, 0, 0, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final Z term = mPolynomials.getValue(2 * n).coeff(k);
    return (k == 0 ? Z.ONE.subtract(term) : term.negate()).divide2();
  }
}
