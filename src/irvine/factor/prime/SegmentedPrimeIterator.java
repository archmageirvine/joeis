package irvine.factor.prime;

import java.util.Arrays;

/**
 * Iterate over primes in increasing order using a segmented sieve of odd numbers.
 * @author Gregory Morse
 */
public final class SegmentedPrimeIterator {

  private static final int SIZE = 1 << 20;
  private static final int PERIOD = 3 * 5 * 7 * 11 * 13;
  private static final long[] PATTERN = pattern();

  private static long[] pattern() {
    final long[] pattern = new long[PERIOD];
    for (final int p : new int[] {3, 5, 7, 11, 13}) {
      for (int k = p / 2; k < PERIOD * Long.SIZE; k += p) {
        pattern[k >>> 6] |= 1L << k;
      }
    }
    return pattern;
  }

  private final Fast mPrime = new Fast();
  private final long[] mComposite = new long[SIZE / Long.SIZE];
  private int[] mPrimes = new int[256];
  private int[] mNext = new int[256];
  private int mCount = 0;
  private long mCandidate = 17;
  private long mBase = 1;
  private int mWord = -1;
  private long mBits = 0;
  private boolean mFirst = true;

  private void sieve() {
    final int phase = (int) ((mBase - 1) / (2 * Long.SIZE) % PERIOD);
    for (int k = 0, pos = phase; k < mComposite.length; pos = 0) {
      final int len = Math.min(PERIOD - pos, mComposite.length - k);
      System.arraycopy(PATTERN, pos, mComposite, k, len);
      k += len;
    }
    if (mBase == 1) {
      mComposite[0] = (mComposite[0] & ~0x7FL) | 0x11L; // Keep 3, 5, 7, 11, 13; exclude 1 and 9.
    }
    final long end = mBase + 2 * SIZE;
    while (mCandidate * mCandidate < end) {
      if (mCount == mPrimes.length) {
        mPrimes = Arrays.copyOf(mPrimes, 2 * mCount);
        mNext = Arrays.copyOf(mNext, 2 * mCount);
      }
      if (mCandidate > Integer.MAX_VALUE - SIZE) {
        throw new UnsupportedOperationException("Prime sieve index too large");
      }
      mPrimes[mCount] = (int) mCandidate;
      mNext[mCount++] = (int) ((mCandidate * mCandidate - mBase) / 2);
      mCandidate = mPrime.nextPrime(mCandidate);
    }
    for (int i = 0; i < mCount; ++i) {
      final int p = mPrimes[i];
      int k = mNext[i];
      while (k < SIZE) {
        mComposite[k >>> 6] |= 1L << k;
        k += p;
      }
      mNext[i] = k - SIZE;
    }
  }

  /**
   * Return the next prime, starting at 2.
   * @return next prime
   * @throws UnsupportedOperationException if the sieve index cannot fit in an int
   */
  public long nextPrime() {
    if (mFirst) {
      mFirst = false;
      sieve();
      return 2;
    }
    while (mBits == 0) {
      if (++mWord == mComposite.length) {
        mBase += 2 * SIZE;
        mWord = 0;
        sieve();
      }
      mBits = ~mComposite[mWord];
    }
    final int bit = Long.numberOfTrailingZeros(mBits);
    mBits &= mBits - 1;
    return mBase + 2L * (mWord * Long.SIZE + bit);
  }
}
