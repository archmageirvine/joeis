package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A358961 a(n) = coefficient of x^n in A(x) such that: 1 = Sum_{n=-oo..+oo} x^n * (A(x) - x^(2*n+1))^(n-1).
 * @author Gregory Morse
 */
public class A358961 extends BilateralCoefficientSequence {

  private final int mStride;

  /**
   * Construct the series.
   * @param stride stride parameter
   */
  protected A358961(final int stride) {
    mStride = stride;
  }

  /** Construct the sequence. */
  public A358961() {
    this(2);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n; k <= n; ++k) {
      sum = sum.add(term(n - k, k - 1, 1, -1, mStride * (k + 1) - 1, -1, k - 1));
    }
    return sum;
  }
}
