package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Triangle of scaled terminating hypergeometric coefficients.
 * @author Gregory Morse
 */
public class TerminatingHypergeometricTriangle extends BaseTriangle {
  private final int mBase;
  private final Z mNumerator;

  /**
   * Choose the scale and the rational argument.
   * @param base column scale and argument denominator
   * @param numerator argument numerator
   */
  public TerminatingHypergeometricTriangle(final int base, final int numerator) {
    mBase = base;
    mNumerator = Z.valueOf(numerator);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Cancel the falling factorial in the hypergeometric denominator.
    Z value = Z.ZERO;
    Z power = Z.ONE;
    for (int j = 0; j <= k; ++j) {
      value = value.multiply(mBase).add(Binomial.binomial(k, j).multiply(Functions.FACTORIAL.z(n - j)).multiply(power));
      power = power.multiply(mNumerator);
    }
    return value;
  }
}
