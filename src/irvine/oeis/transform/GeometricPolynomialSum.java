package irvine.oeis.transform;

import java.util.function.LongFunction;

import irvine.math.z.Z;

/**
 * Geometrically weighted sums of polynomial values.
 * @author Gregory Morse
 */
public final class GeometricPolynomialSum {

  private GeometricPolynomialSum() { }

  /**
   * Compute the sum of <code>f(j)/2^(j+1)</code> over nonnegative j.
   * @param degree upper bound on the degree of the polynomial
   * @param f integer-valued polynomial
   * @return the sum
   */
  public static Z sum(final long degree, final LongFunction<Z> f) {
    // Each binomial(j,k) has weighted sum 1. Thus sum the forward differences
    // through degree d, using the weights [x^j] (1 - (x-1)^(d+1))/(2-x).
    Z bin = (degree & 1) == 0 ? Z.NEG_ONE : Z.ONE;
    Z weight = Z.ONE;
    Z sum = Z.ZERO;
    for (long j = 0; j <= degree; ++j) {
      weight = weight.subtract(bin).divide2();
      if (!weight.isZero()) {
        sum = sum.add(weight.multiply(f.apply(j)));
      }
      bin = bin.multiply(j - degree - 1).divide(j + 1);
    }
    return sum;
  }
}
