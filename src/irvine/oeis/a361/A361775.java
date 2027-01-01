package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A361775 Expansion of g.f. A(x) satisfying x = Sum_{n=-oo..+oo} (-1)^n * x^n * A(x)^n * (A(x)^n + x^n)^n.
 * @author Gregory Morse
 */
public class A361775 extends BilateralCoefficientSequence {

  private final int mExponent;

  /**
   * Construct the series.
   * @param exponent exponent parameter
   */
  protected A361775(final int exponent) {
    mExponent = exponent;
  }

  /** Construct the sequence. */
  public A361775() {
    this(0);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = power(n - 1, mExponent);
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, term(n - k, k * (k + 1), 1, 1, k, -k, k));
    }
    return sum;
  }
}
