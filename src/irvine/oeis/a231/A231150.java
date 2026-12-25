package irvine.oeis.a231;

import irvine.math.polynomial.ChebyshevPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A231150 Array of coefficients of numerator polynomials of the rational function p(n, x^(1/2)+x^(-1/2)), where p(n,x) is the n-th Chebyshev polynomial of the 1st kind.
 * @author Gregory Morse
 */
public class A231150 extends BaseTriangle {
  private final ChebyshevPolynomials mPolynomials = new ChebyshevPolynomials(1);

  /** Construct the sequence. */
  public A231150() {
    super(0, 1, 0, n -> n + 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final Polynomial<Z> source = mPolynomials.getValue(n);
    Z total = Z.ZERO;
    for (int j = n & 1; j <= n; j += 2) {
      total = total.add(source.coeff(j).multiply(Binomial.binomial(j, k - (n - j) / 2)));
    }
    return total;
  }
}
