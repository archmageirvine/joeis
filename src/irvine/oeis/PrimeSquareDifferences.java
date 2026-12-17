package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Positive differences of squares of two primes, in blocks of consecutive integers.
 * @author Gregory Morse
 */
public class PrimeSquareDifferences extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int[] mCounts = new int[1 << 16];
  private final boolean mConsecutive;
  private final IntUnaryOperator mCopies;
  private long mEnd = 0;
  private int mPosition = mCounts.length;
  private int mRemaining = 0;

  /**
   * Construct the sequence.
   * @param consecutive restrict to consecutive primes
   * @param copies number of times to emit an integer given its representation count
   */
  protected PrimeSquareDifferences(final boolean consecutive, final IntUnaryOperator copies) {
    mConsecutive = consecutive;
    mCopies = copies;
  }

  /**
   * Construct the sequence for a specified number of representations.
   * @param ways required number of pairs of primes
   */
  protected PrimeSquareDifferences(final int ways) {
    this(false, count -> count == ways ? 1 : 0);
  }

  private void fill() {
    mEnd = Math.addExact(mEnd, mCounts.length);
    final long last = mEnd;
    final long first = last - mCounts.length + 1;
    Arrays.fill(mCounts, 0);
    // When q = 2 the difference is odd.
    for (long p = 3; p <= (last + 4) / p; p = mPrime.nextPrime(p)) {
      if (p * p - 4 >= first) {
        ++mCounts[(int) (p * p - 4 - first)];
      }
      if (mConsecutive) {
        break;
      }
    }
    // Otherwise write p = v + u, q = v - u. The difference is 4uv
    // and v and u have opposite parity. Each factor pair occurs once.
    for (long u = 1; u <= last / 4 / (u + 3); ++u) {
      final long step = 4 * u;
      final long lo = Math.max(u + 3, (first - 1) / step + 1);
      for (long v = lo + ((lo + u + 1) & 1); v <= last / step; v += 2) {
        if (mPrime.isPrime(v - u) && mPrime.isPrime(v + u) && (!mConsecutive || mPrime.nextPrime(v - u) == v + u)) {
          ++mCounts[(int) (step * v - first)];
        }
      }
    }
    mPosition = 0;
  }

  /** Advance one positive integer and return its number of representations. */
  protected int nextCount() {
    if (mPosition == mCounts.length) {
      fill();
    }
    return mCounts[mPosition++];
  }

  /** Return the integer most recently counted. */
  protected long current() {
    return mEnd - mCounts.length + mPosition;
  }

  @Override
  public Z next() {
    while (mRemaining == 0) {
      mRemaining = mCopies.applyAsInt(nextCount());
    }
    --mRemaining;
    return Z.valueOf(current());
  }
}
