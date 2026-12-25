package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Sums of Catalan powers shifted by squares or triangular numbers.
 * @author Gregory Morse
 */
public class CatalanThetaSequence extends Sequence0 {

  private static final class ShiftedPower {
    private final long mShift;
    private final long mExponent;
    private final boolean mNegate;
    private Z mCoefficient = Z.ONE;

    private ShiftedPower(final long shift, final long exponent, final boolean negate) {
      mShift = shift;
      mExponent = exponent;
      mNegate = negate;
    }

    private Z value(final long n) {
      final long d = n - mShift;
      if (d > 0) {
        final long a = 2 * d + mExponent;
        // Ratio of consecutive Lagrange coefficients of C(x)^mExponent.
        // Restart at the singular index for negative powers.
        mCoefficient = d + mExponent == 0 ? CatalanThetaCoefficients.power(d, mExponent)
          : mCoefficient.multiply(a - 1).multiply(a - 2).divide(d * (d + mExponent));
      }
      return mNegate ? mCoefficient.negate() : mCoefficient;
    }
  }

  private final int mSlope;
  private final int mIntercept;
  private final boolean mAlternating;
  private final boolean mSquares;
  private final List<ShiftedPower> mPowers = new ArrayList<>();
  private long mN = -1;
  private long mK;

  /**
   * Construct the series.
   * @param slope slope of the Catalan exponent
   * @param intercept constant in the Catalan exponent
   * @param alternating whether to use signs (-1)^k
   * @param squares use squares rather than triangular shifts
   */
  protected CatalanThetaSequence(final int slope, final int intercept, final boolean alternating, final boolean squares) {
    mSlope = slope;
    mIntercept = intercept;
    mAlternating = alternating;
    mSquares = squares;
    mK = squares ? 1 : 0;
    if (squares) {
      add(0, 0);
    }
  }

  private void add(final long shift, final long k) {
    mPowers.add(new ShiftedPower(shift, mSlope * k + mIntercept, mAlternating && (k & 1) != 0));
  }

  @Override
  public Z next() {
    ++mN;
    final long shift = mSquares ? mK * mK : mK * (mK + 1) / 2;
    if (shift == mN) {
      add(shift, mK);
      add(shift, mSquares ? -mK : -mK - 1);
      ++mK;
    }
    Z total = Z.ZERO;
    for (final ShiftedPower p : mPowers) {
      total = total.add(p.value(mN));
    }
    return total;
  }
}
