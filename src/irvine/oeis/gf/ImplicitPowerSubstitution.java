package irvine.oeis.gf;

import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;

/**
 * Series A for which [x^n] A(x/A(x)^p(n)) vanishes for n &gt; 1.
 * @author Gregory Morse
 */
public class ImplicitPowerSubstitution extends ImplicitPowerSeries {

  private final LongUnaryOperator mExponent;

  /**
   * Construct the series.
   * @param exponent exponent of the denominator
   */
  protected ImplicitPowerSubstitution(final LongUnaryOperator exponent) {
    mExponent = exponent;
  }

  @Override
  protected Z solve(final int n) {
    final long p = mExponent.applyAsLong(n);
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.subtract(power(k, 1).multiply(power(n - k, Math.multiplyExact(-p, k))));
    }
    return sum;
  }
}
