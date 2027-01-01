package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359672 a(n) = coefficient of x^n in A(x) where x = Sum_{n=-oo..+oo} (-1)^(n-1) * x^n * (1 + x^n*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A359672 extends BilateralCoefficientSequence {

  private final int mScale;

  /**
   * Construct the series.
   * @param scale scale parameter
   */
  protected A359672(final int scale) {
    mScale = scale;
  }

  /** Construct the sequence. */
  public A359672() {
    this(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) == 0, term(n - k, 0, mScale, 1, k, k, k));
    }
    return sum;
  }
}
