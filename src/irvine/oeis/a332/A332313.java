package irvine.oeis.a332;

import irvine.factor.util.GaussianDivisorCountSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A332313 Numbers k such that k, k + 1 and k + 2 have the same number of divisors in Gaussian integers.
 * @author Gregory Morse
 */
public class A332313 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final GaussianDivisorCountSieve mSieve = new GaussianDivisorCountSieve(BLOCK_SIZE, 1);
  private final int mLength;
  private long mStart = 1 - BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;
  private long mPrevious = -1;
  private int mRun = 0;

  /** Construct the sequence. */
  public A332313() {
    this(3);
  }

  /**
   * Construct the sequence for a specified run length.
   * @param length length of the run with equal Gaussian divisor counts
   */
  protected A332313(final int length) {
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
      final long count = mSieve.count(mPosition++);
      mRun = count == mPrevious ? mRun + 1 : 1;
      mPrevious = count;
      if (mRun >= mLength) {
        return Z.valueOf(mStart + mPosition - mLength);
      }
    }
  }
}
