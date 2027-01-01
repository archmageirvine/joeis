package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A359721 a(n) = coefficient of x^n in the power series A(x) such that: x = Sum_{n=-oo..+oo} (-1)^n * x^n * (1 + x^n)^n * A(x)^n.
 * @author Gregory Morse
 */
public class A359721 extends BilateralCoefficientSequence {

  private final int mScale;

  /**
   * Construct the series.
   * @param scale scale parameter
   */
  protected A359721(final int scale) {
    mScale = scale;
  }

  /** Construct the sequence. */
  public A359721() {
    this(1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = -n - 1; k <= n; ++k) {
      sum = sum.signedAdd((k & 1) != 0, term(n - k, k, mScale, 1, k, 0, k));
    }
    return sum;
  }
}
