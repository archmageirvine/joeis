package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359711 a(n) = coefficient of x^n in A(x) such that 1 = Sum_{n=-oo..+oo} (-x)^n * (A(x) + x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A359711 extends BilateralCoefficientSequence {

  private final int mScale;

  /**
   * Construct the series.
   * @param scale scale parameter
   */
  protected A359711(final int scale) {
    mScale = scale;
  }

  /** Construct the sequence. */
  public A359711() {
    this(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      if (k != 0 && k != -1) {
        sum = sum.signedAdd((k & 1) != 0, term(n - k, k + 1, mScale, 1, k - 1, -1, k + 1));
      }
    }
    return sum.divide(mScale);
  }
}
