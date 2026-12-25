package irvine.oeis;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Gaussian polynomial formulas for q-Catalan and q-Narayana statistics.
 * @author Gregory Morse
 */
public final class CatalanQPolynomials {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private CatalanQPolynomials() { }

  private static Polynomial<Z> gaussian(final int n, final int k) {
    return Polynomial.create(GaussianBinomialPolynomials.polynomial(n, k, Integer.MAX_VALUE));
  }

  // Multiply by (1 - q) and divide by (1 - q^width).
  private static Polynomial<Z> divideByQInteger(final Polynomial<Z> numerator, final int width) {
    final Z[] coefficients = new Z[numerator.degree() - width + 2];
    for (int k = 0; k < coefficients.length; ++k) {
      final Z difference = numerator.coeff(k).subtract(k == 0 ? Z.ZERO : numerator.coeff(k - 1));
      coefficients[k] = k < width ? difference : difference.add(coefficients[k - width]);
    }
    return Polynomial.create(coefficients);
  }

  /**
   * Extended Catalan polynomial, alternating Catalan and Gaussian polynomials.
   * @param n index
   * @return polynomial
   */
  public static Polynomial<Z> extended(final int n) {
    final Polynomial<Z> p = gaussian(n, n / 2);
    return (n & 1) == 1 ? p : divideByQInteger(p, n / 2 + 1);
  }

  /**
   * A q-Narayana polynomial with zero-based column.
   * @param n positive row index
   * @param k column index from 0 to n - 1
   * @return polynomial
   */
  public static Polynomial<Z> narayana(final int n, final int k) {
    return divideByQInteger(RING.multiply(gaussian(n, k), gaussian(n - 1, k)), k + 1);
  }
}
