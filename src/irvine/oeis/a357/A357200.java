package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357200 Coefficients in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} x^n * (1 - x^(n+1))^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357200 extends BilateralCoefficientSequence {

  private final int mExponent;

  /**
   * Construct the series.
   * @param exponent exponent parameter
   */
  protected A357200(final int exponent) {
    mExponent = exponent;
  }

  /** Construct the sequence. */
  public A357200() {
    this(0);
  }

  @Override
  protected Z solve(final int n) {
    // Combine the poles at -1 and -2 before extracting coefficients.
    Z sum = Z.ONE.add(power(n - 1, mExponent + 2));
    for (int k = -n - 2; k < n; ++k) {
      if (k != -1 && k != -2) {
        sum = sum.subtract(term(n - 1 - k, k + 2, 1, -1, k + 1, 0, k + 1));
      }
    }
    return sum;
  }
}
