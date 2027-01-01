package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357158 a(n) = coefficient of x^n in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} n * x^n * (1 - x^n)^n * A(x)^n.
 * @author Gregory Morse
 */
public class A357158 extends BilateralCoefficientSequence {

  private final int mShift;

  /**
   * Construct the series.
   * @param shift shift parameter
   */
  protected A357158(final int shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A357158() {
    this(0);
  }

  @Override
  protected Z solve(final int n) {
    Z sum = Z.ZERO;
    for (int k = -n - mShift - 1; k <= n; ++k) {
      if (k > 0 || k < -mShift) {
        Z weight = Z.ONE;
        for (int j = 0; j <= mShift; ++j) {
          weight = weight.multiply(k + j).divide(j + 1);
        }
        sum = sum.add(term(n - k, k + mShift, 1, -1, k + mShift, 0, k).multiply(weight));
      }
    }
    return sum;
  }
}
