package irvine.oeis.base;

import irvine.math.z.Negabinary;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Start positions of runs of positive or negative negabinary-Niven numbers.
 * @author Gregory Morse
 */
public class NegabinaryNivenSequence extends Sequence1 {

  private static final long LIMIT = 1L << 61;
  private final int mLength;
  private final boolean mPositive;
  private final boolean mNegative;
  private long mSmall = 0;
  private Z mLarge;
  private int mRun = 0;

  /**
   * Construct the run sequence.
   * @param length run length
   * @param positive test the positive digit sum
   * @param negative test the negative digit sum
   */
  protected NegabinaryNivenSequence(final int length, final boolean positive, final boolean negative) {
    mLength = length;
    mPositive = positive;
    mNegative = negative;
  }

  private boolean accept(final boolean ok) {
    mRun = ok ? (mRun < mLength ? mRun + 1 : mLength) : 0;
    return mRun == mLength;
  }

  @Override
  public Z next() {
    while (mSmall < LIMIT) {
      final long n = ++mSmall;
      if (accept((!mPositive || n % Negabinary.digitSum(n) == 0) && (!mNegative || n % Negabinary.digitSum(-n) == 0))) {
        return Z.valueOf(n - mLength + 1);
      }
    }
    if (mLarge == null) {
      mLarge = Z.valueOf(mSmall);
    }
    while (true) {
      mLarge = mLarge.add(1);
      if (accept((!mPositive || mLarge.mod(Negabinary.bits(mLarge).bitCount()) == 0)
        && (!mNegative || mLarge.mod(Negabinary.bits(mLarge.negate()).bitCount()) == 0))) {
        return mLarge.add(1L - mLength);
      }
    }
  }
}
