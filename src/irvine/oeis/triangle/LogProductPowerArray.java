package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Bivariate exponential coefficients of powers of the reciprocal of one minus a product of two logarithms.
 * @author Gregory Morse
 */
public class LogProductPowerArray extends UpperLeftTriangle {

  private final int mPower;
  private final int mShift;

  /**
   * Construct the array.
   * @param offset sequence offset
   * @param origin smallest row and column index; at 1 the coefficients are normalized by the power
   * @param power denominator power
   * @param shift include the extra factors 1/(1-x) and 1/(1-y)
   */
  protected LogProductPowerArray(final int offset, final int origin, final int power, final boolean shift) {
    super(offset, origin, origin, -1);
    mPower = power;
    mShift = shift ? 1 : 0;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n < mRow0 || k < mCol0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = mRow0; j <= Math.min(n, k); ++j) {
      final Z coeff = Binomial.binomial((long) mPower + j - 1, j).multiply(Functions.FACTORIAL.z(j).square());
      sum = sum.add(coeff.multiply(Functions.STIRLING1.z(n + mShift, j + mShift).abs())
        .multiply(Functions.STIRLING1.z(k + mShift, j + mShift).abs()));
    }
    return mRow0 == 0 ? sum : sum.divide(mPower);
  }
}
