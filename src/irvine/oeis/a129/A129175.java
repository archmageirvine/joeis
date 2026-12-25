package irvine.oeis.a129;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A129175 Triangle read by rows: MacMahon's q-analog of the Catalan numbers.
 * @author Gregory Morse
 */
public class A129175 extends FinitePolynomialRows {

  private static Polynomial<Z> row(final int n) {
    final Polynomial<Z> numerator = gaussian(2 * n, n);
    final Z[] coefficients = new Z[numerator.degree() - n + 1];
    Z previous = Z.ZERO;
    for (int k = 0; k < coefficients.length; ++k) {
      Z next = numerator.coeff(k).subtract(previous);
      if (k > n) {
        next = next.add(coefficients[k - n - 1]);
      }
      coefficients[k] = next;
      previous = numerator.coeff(k);
    }
    return Polynomial.create(coefficients);
  }

  private static Polynomial<Z> gaussian(final int n, final int k) {
    return Polynomial.create(GaussianBinomialPolynomials.polynomial(n, k, Integer.MAX_VALUE));
  }

  /** Construct the sequence. */
  public A129175() {
    super(0, 0, A129175::row);
  }
}
