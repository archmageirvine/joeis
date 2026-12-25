package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Runs of positive integers divisible by the digit sum of a specified representation.
 * @author Gregory Morse
 */
public abstract class RepresentationNivenRuns extends Sequence1 {

  private static final long LIMIT = 1L << 52;
  private final int mLength;
  private long mN;
  private int mRun;
  private Z mLarge;

  /**
   * Construct the start positions of runs of a specified length.
   * @param length length of the required run
   */
  protected RepresentationNivenRuns(final int length) {
    mLength = length;
  }

  /**
   * Return the representation weight of a small integer.
   * @param n integer
   * @return digit sum
   */
  protected abstract int weight(long n);

  /**
   * Return the representation weight of an arbitrary integer.
   * @param n integer
   * @return digit sum
   */
  protected abstract int weight(Z n);

  private boolean accepts(final long n) {
    final int weight = weight(n);
    return weight != 0 && n % weight == 0;
  }

  @Override
  public Z next() {
    while (mN < LIMIT) {
      if (mRun == 0 && mN <= LIMIT - mLength) {
        // After a failure, the next possible end is a full run away.
        // Only a passing endpoint requires the preceding weights.
        mN += mLength;
        if (accepts(mN)) {
          mRun = 1;
          while (mRun < mLength && accepts(mN - mRun)) {
            ++mRun;
          }
        }
      } else {
        mRun = accepts(++mN) ? (mRun < mLength ? mRun + 1 : mLength) : 0;
      }
      if (mRun == mLength) {
        return Z.valueOf(mN - mLength + 1);
      }
    }
    if (mLarge == null) {
      mLarge = Z.valueOf(mN);
    }
    while (true) {
      mLarge = mLarge.add(1);
      final int w = weight(mLarge);
      mRun = w != 0 && mLarge.mod(w) == 0 ? (mRun < mLength ? mRun + 1 : mLength) : 0;
      if (mRun == mLength) {
        return mLarge.add(1L - mLength);
      }
    }
  }
}
