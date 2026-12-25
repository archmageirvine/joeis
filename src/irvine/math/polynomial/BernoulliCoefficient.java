package irvine.math.polynomial;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Coefficients and related rational quantities of Bernoulli polynomials.
 * @author Gregory Morse
 */
public final class BernoulliCoefficient {
  private BernoulliCoefficient() { }

  /**
   * Recover a coefficient of a Bernoulli polynomial.
   * @param n degree
   * @param k exponent
   * @return the coefficient
   */
  public static Q coefficient(final int n, final int k) {
    return Functions.BERNOULLI.q(n - k).multiply(Binomial.binomial(n, k));
  }

  /**
   * Common denominator of the Bernoulli polynomial coefficients.
   * @param n degree
   * @return the denominator
   */
  public static Z denominator(final int n) {
    Z result = Z.ONE;
    for (int k = 0; k < n; ++k) {
      result = result.lcm(coefficient(n, k).den());
    }
    return result;
  }

  /**
   * Recover a coefficient of the sum of nth powers up to x.
   * @param n power being summed
   * @param k exponent in the resulting polynomial
   * @return the coefficient
   */
  public static Q powerSum(final int n, final int k) {
    if (k == 0) {
      return Q.ZERO;
    }
    final int d = n + 1 - k;
    return (d == 1 ? Q.HALF : Functions.BERNOULLI.q(d)).multiply(Binomial.binomial(n + 1, k)).divide(n + 1);
  }

  /**
   * Inner product of two positive-degree Bernoulli polynomials on the unit interval.
   * @param n first degree
   * @param k second degree
   * @return the integral
   */
  public static Q innerProduct(final int n, final int k) {
    final Q value = Functions.BERNOULLI.q(n + k).divide(Binomial.binomial(n + k, k));
    return (n & 1) == 1 ? value : value.negate();
  }

  /**
   * Apply half-order differentiation to a Bernoulli polynomial at 1.
   * @param n degree
   * @param caputo true to omit the constant coefficient
   * @return the derivative multiplied by the square root of pi
   */
  public static Q halfDerivative(final int n, final boolean caputo) {
    Q sum = Q.ZERO;
    Q weight = Q.ONE;
    for (int k = 0; k <= n; ++k) {
      if (k != 0 || !caputo) {
        sum = sum.add(coefficient(n, k).multiply(weight));
      }
      weight = weight.multiply(2L * k + 2).divide(2L * k + 1);
    }
    return sum;
  }
}
