package irvine.oeis.a332;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Runs of equal Eisenstein divisor counts.
 * @author Gregory Morse
 */
class EisensteinDivisorRuns extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mSieve = SegmentedMultiplicativeSieve.eisensteinDivisors(BLOCK_SIZE, 1);
  private final int mLength;
  private long mStart = 1 - BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;
  private long mPrevious = -1;
  private int mRun = 0;

  EisensteinDivisorRuns(final int length) {
    mLength = length;
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == BLOCK_SIZE) {
        mStart += BLOCK_SIZE;
        mSieve.sieve(mStart, 1);
        mPosition = 0;
      }
      final long count = mSieve.value(mPosition++);
      mRun = count == mPrevious ? mRun + 1 : 1;
      mPrevious = count;
      if (mRun >= mLength) {
        return Z.valueOf(mStart + mPosition - mLength);
      }
    }
  }
}
