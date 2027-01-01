package irvine.oeis.a380;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A380066 G.f. A(x) satisfies 1/2 = Sum_{n=-oo..+oo} x^n*A(x)^n * (A(x)^n + x)^(n-1) * (A(x) + x^n)^(n-1).
 * @author Gregory Morse
 */
public class A380066 extends BilateralCoefficientSequence {

  private final List<Z> mR = new ArrayList<>();
  private Z mPrev = Z.ZERO;
  private final int mSlope;
  private final int mScale;

  /**
   * Construct the series.
   * @param slope slope of the binomial exponent
   * @param scale coefficient of x and A in the respective binomials
   */
  protected A380066(final int slope, final int scale) {
    mSlope = slope;
    mScale = scale;
    mR.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A380066() {
    this(1, 1);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n; k <= n; ++k) {
      if (k != 0) {
        final int r = mSlope * k - 1;
        final int limit = k < 0 ? n - mSlope * k * k : Math.min(r, n - k);
        Z bin = Z.ONE;
        for (int i = 0; i <= limit; ++i) {
          sum = sum.add(term(n - k - i, k * (1 + r - i) + r, mScale, 1, k, -1, r).multiply(bin));
          bin = bin.multiply((long) mScale * (r - i)).divide(i + 1);
        }
      }
    }
    // With R the sum over k != 0, (1+c*x)(1+c*A)(1-(1+c)R) = 1+c.
    mR.add(sum);
    Z coeff = sum;
    for (int i = 1; i <= n; ++i) {
      coeff = coeff.add(power(n - i, 1).multiply(mScale).multiply(mR.get(i)));
    }
    final Z product = coeff.add(mPrev.multiply(mScale));
    mPrev = coeff;
    return product.multiply(1 + mScale).divide(mScale)
      .subtract(power(n - 1, 1).multiply(mScale)).subtract(n == 1 ? 1 : 0);
  }
}
