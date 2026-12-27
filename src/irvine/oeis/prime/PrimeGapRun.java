package irvine.oeis.prime;

import java.util.function.LongPredicate;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A specified prime from each block of consecutive gaps satisfying a predicate.
 * @author Gregory Morse
 */
public class PrimeGapRun extends AbstractSequence {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final LongPredicate mTest;
  private final int mLength;
  private final long[] mHistory;
  private long mP = mPrimes.nextPrime();
  private int mPosition;
  private int mRun;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param length number of consecutive gaps
   * @param back number of primes to go back from the end of the block
   * @param test condition on each gap
   */
  public PrimeGapRun(final int offset, final int length, final int back, final LongPredicate test) {
    super(offset);
    mLength = length;
    mHistory = new long[back + 1];
    mTest = test;
    mHistory[0] = mP;
  }

  @Override
  public Z next() {
    do {
      final long q = mPrimes.nextPrime();
      mRun = mTest.test(q - mP) ? mRun + 1 : 0;
      mP = q;
      mPosition = (mPosition + 1) % mHistory.length;
      mHistory[mPosition] = q;
    } while (mRun < mLength);
    return Z.valueOf(mHistory[(mPosition + 1) % mHistory.length]);
  }
}
