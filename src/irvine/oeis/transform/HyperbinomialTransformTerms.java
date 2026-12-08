package irvine.oeis.transform;

import java.util.function.LongFunction;

import irvine.math.z.Z;

/**
 * Iterated hyperbinomial transforms, given by binomial convolution
 * with the forest polynomials from the rooted-tree exponential series.
 * @author Gregory Morse
 */
public final class HyperbinomialTransformTerms {

  private HyperbinomialTransformTerms() {
  }

  /**
   * Coefficient of the exponential series for the indicated power of
   * the hyperbinomial multiplier.
   * @param n coefficient index
   * @param power the number of transforms
   * @return the coefficient multiplied by n!
   */
  public static Z kernel(final long n, final long power) {
    if (n == 0) {
      return Z.ONE;
    }
    return power == 0 ? Z.ZERO : Z.valueOf(power).add(n).pow(n - 1).multiply(power);
  }

  /**
   * Extract a single term of the repeated transform.
   * @param n term index, starting at zero
   * @param power the number of transforms
   * @param source input sequence
   * @return the transformed term
   */
  public static Z term(final long n, final long power, final LongFunction<Z> source) {
    if (power == 0) {
      return source.apply(n);
    }
    Z total = Z.ZERO;
    Z coefficient = Z.ONE;
    for (long j = 0; j <= n; ++j) {
      total = total.add(coefficient.multiply(kernel(j, power)).multiply(source.apply(n - j)));
      if (j < n) {
        coefficient = coefficient.multiply(n - j).divide(j + 1);
      }
    }
    return total;
  }
}
