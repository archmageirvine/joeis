package irvine.oeis.gf;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Coefficients of shifted positive and negative powers of the Catalan generating function.
 * @author Gregory Morse
 */
public final class CatalanThetaCoefficients {

  private CatalanThetaCoefficients() { }

  /**
   * Return the coefficient of x^n in C(x)^p, where C=1+x*C^2.
   * @param n degree
   * @param p integer exponent
   * @return the coefficient
   */
  public static Z power(final long n, final long p) {
    if (n == 0) {
      return Z.ONE;
    }
    return p == 0 ? Z.ZERO : Binomial.binomial(2 * n + p - 1, n - 1).multiply(p).divide(n);
  }

  private static Z term(final long n, final long k, final int slope, final int intercept, final boolean alternating) {
    final Z value = power(n, slope * k + intercept);
    return alternating && (k & 1) != 0 ? value.negate() : value;
  }

  /**
   * Return the contribution from a single triangular shift.
   * @param n degree
   * @param column shift
   * @param slope slope of the Catalan exponent
   * @param intercept constant in the Catalan exponent
   * @param alternating whether to weight the kth term by (-1)^k
   * @return the coefficient
   */
  public static Z triangular(final long n, final int column, final int slope, final int intercept, final boolean alternating) {
    final long u = 8L * column + 1;
    final long r = Functions.SQRT.l(u);
    if (r * r != u) {
      return Z.ZERO;
    }
    final long k = (r - 1) / 2;
    return term(n - column, k, slope, intercept, alternating).add(term(n - column, -k - 1, slope, intercept, alternating));
  }
}
