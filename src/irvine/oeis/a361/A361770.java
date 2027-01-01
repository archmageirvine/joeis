package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A361770 Expansion of g.f. A(x) satisfying A(x) = Sum_{n=-oo..+oo} (-1)^n * x^n * (A(x)^2 + x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A361770 extends BilateralCoefficientSequence {

  private final int mExponent;

  /**
   * Construct the series.
   * @param exponent exponent parameter
   */
  protected A361770(final int exponent) {
    mExponent = exponent;
  }

  /** Construct the sequence. */
  public A361770() {
    this(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = power(n, mExponent);
    for (int k = -n - 1; k <= n; ++k) {
      if (k != -1) {
        sum = sum.signedAdd((k & 1) != 0, term(n - k, (k + 1) * (mExponent + 1), 1, 1, k - 1, -mExponent - 1, k + 1));
      }
    }
    return sum;
  }
}
