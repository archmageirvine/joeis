package irvine.math.polynomial;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Exact integer evaluations and scaled coefficients of classical polynomials.
 * @author Gregory Morse
 */
public final class OrthogonalPolynomialValues {
  private OrthogonalPolynomialValues() { }

  /**
   * Evaluate a Chebyshev polynomial at an integer using doubling.
   * @param n order
   * @param x argument
   * @param second true for the second kind
   * @return the polynomial value
   */
  public static Z chebyshev(final int n, final long x, final boolean second) {
    Z value = Z.ONE;
    Z previous = Z.ZERO;
    final Z twice = Z.valueOf(x).multiply2();
    for (int bit = Integer.highestOneBit(n); bit != 0; bit >>>= 1) {
      final Z doubled = value.square().subtract(previous.square());
      final Z before = previous.multiply(value.subtract(previous.multiply(x))).multiply2();
      if ((n & bit) == 0) {
        value = doubled;
        previous = before;
      } else {
        value = twice.multiply(doubled).subtract(before);
        previous = doubled;
      }
    }
    return second ? value : value.subtract(previous.multiply(x));
  }

  /**
   * Evaluate a scaled second-kind Chebyshev polynomial.
   * @param n order
   * @param k scale
   * @param minus true if the numerator of the argument is 1-k^2
   * @return k^n U_n((1 +/- k^2)/(2k))
   */
  public static Z scaledSecond(final int n, final int k, final boolean minus) {
    final Z square = Z.valueOf(k).square();
    final Z weight = minus ? Z.ONE.subtract(square) : Z.ONE.add(square);
    Z current = Z.ONE;
    Z previous = Z.ZERO;
    for (int j = 0; j < n; ++j) {
      final Z next = weight.multiply(current).subtract(square.multiply(previous));
      previous = current;
      current = next;
    }
    return current;
  }

  /**
   * Evaluate the second-kind Chebyshev polynomial at half an integer.
   * @param n order
   * @param x twice the argument
   * @return the polynomial value
   */
  public static Z dilatedSecond(final int n, final int x) {
    Z current = Z.ONE;
    Z previous = Z.ZERO;
    for (int j = 0; j < n; ++j) {
      final Z next = current.multiply(x).subtract(previous);
      previous = current;
      current = next;
    }
    return current;
  }

  /**
   * Evaluate the physicists' Hermite polynomial.
   * @param n order
   * @param x argument
   * @return the polynomial value
   */
  public static Z hermite(final int n, final long x) {
    final Z twice = Z.valueOf(x).multiply2();
    Z previous = Z.ZERO;
    Z current = Z.ONE;
    for (int k = 0; k < n; ++k) {
      final Z next = twice.multiply(current).subtract(previous.multiply(2L * k));
      previous = current;
      current = next;
    }
    return current;
  }

  /**
   * Evaluate a Legendre polynomial with a power-of-two scale.
   * @param n order
   * @param x argument
   * @param scale exponent of two
   * @return scaled polynomial value, for integral scaled values
   */
  public static Z legendre(final int n, final long x, final long scale) {
    Z previous = Z.ZERO;
    Z current = Z.ONE;
    for (int k = 0; k < n; ++k) {
      final Z next = current.multiply(x).multiply(4L * k + 2).subtract(previous.multiply(4L * k)).divide(k + 1);
      previous = current;
      current = next;
    }
    return scale >= n ? current.shiftLeft(scale - n) : current.shiftRight(n - scale);
  }

  /**
   * Compute a Laguerre coefficient with half-integral parameter.
   * @param n order
   * @param k exponent of the variable
   * @param twiceAlpha twice the parameter
   * @return coefficient in the polynomial scaled by 2^n n!
   */
  public static Z scaledLaguerre(final int n, final int k, final int twiceAlpha) {
    Z value = Binomial.binomial(n, k).shiftLeft(k);
    for (int j = k; j < n; ++j) {
      value = value.multiply(2L * j + 2 + twiceAlpha);
    }
    return (k & 1) == 0 ? value : value.negate();
  }
}
