package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.BilateralCoefficientSequence;

/**
 * A357402 Coefficients in the power series A(x) such that: 2 = Sum_{n=-oo..+oo} x^(2*n+1) * (1 - x^n)^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A357402 extends BilateralCoefficientSequence {

  private final int mConstant;

  /**
   * Construct the series.
   * @param constant constant parameter
   */
  protected A357402(final int constant) {
    mConstant = constant;
  }

  /** Construct the sequence. */
  public A357402() {
    this(2);
  }

  @Override
  protected Z solve(final int n) {
    // The two poles contribute (A - 1/(1-x^2))/(x A^2).
    Z sum = power(n - 1, 2).multiply(mConstant).add((n & 1) == 0 ? 1 : 0);
    for (int k = -n - 2; k <= n / 2; ++k) {
      if (k != -1 && k != -2) {
        sum = sum.subtract(term(n - 2 - 2 * k, k + 2, 1, -1, k, 0, k + 1));
      }
    }
    return sum;
  }
}
