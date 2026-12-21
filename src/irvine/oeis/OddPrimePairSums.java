package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Counts and filters for sums pq + pr + qr with odd primes p <= q <= r.
 * @author Gregory Morse
 */
public class OddPrimePairSums extends AbstractSequence {
  private static final int MAX_BLOCK = 1 << 20;
  private final Fast mPrime = new Fast();
  private final List<Integer> mPrimes = new ArrayList<>();
  private final long mStride;
  private final boolean mFilter;
  private final boolean mRepresented;
  private final boolean mPrimeOnly;
  private long mArgument;
  private long mNextPrime = 3;
  private int[] mCounts = new int[0];
  private int mStart;

  /**
   * Count representations of successive arguments.
   * @param offset first sequence index
   * @param stride coefficient of the index
   * @param intercept constant term of the argument
   */
  protected OddPrimePairSums(final int offset, final int stride, final int intercept) {
    this(offset, (long) stride * offset + intercept, stride, false, false, false);
  }

  /**
   * Filter an arithmetic progression by representability and optionally primality.
   * @param offset first sequence index
   * @param start first candidate
   * @param stride difference between candidates
   * @param represented retain representable rather than unrepresentable arguments
   * @param primeOnly retain only primes
   */
  protected OddPrimePairSums(final int offset, final int start, final int stride, final boolean represented, final boolean primeOnly) {
    this(offset, start, stride, true, represented, primeOnly);
  }

  private OddPrimePairSums(final int offset, final long start, final int stride, final boolean filter,
                           final boolean represented, final boolean primeOnly) {
    super(offset);
    if (stride <= 0) {
      throw new IllegalArgumentException("Expected a positive stride");
    }
    mArgument = start;
    mStride = stride;
    mFilter = filter;
    mRepresented = represented;
    mPrimeOnly = primeOnly;
  }

  private void extend(final int index) {
    // Arguments are read in increasing order; no previous block is needed.
    final int length = Math.min(MAX_BLOCK, Math.max(32, 2 * mCounts.length));
    mStart = index;
    final long lower = 4L * mStart + 3;
    final long upper = 4L * (mStart + (long) length) - 1;
    mCounts = new int[length];
    // The minimum contribution of p and q is 9 + 6r.
    final long largestPrime = (upper - 9) / 6;
    while (mNextPrime <= largestPrime) {
      mPrimes.add(Math.toIntExact(mNextPrime));
      mNextPrime = mPrime.nextPrime(mNextPrime);
    }
    final int[] primes = new int[mPrimes.size()];
    for (int i = 0; i < primes.length; ++i) {
      primes[i] = mPrimes.get(i);
    }
    for (int i = 0; i < primes.length; ++i) {
      final long p = primes[i];
      if (3 * p * p > upper) {
        break;
      }
      for (int j = i; j < primes.length; ++j) {
        final long q = primes[j];
        final long pq = p * q;
        final long sum = p + q;
        if (pq + sum * q > upper) {
          break;
        }
        final long minR = Math.max(q, (lower - pq + sum - 1) / sum);
        final int location = Arrays.binarySearch(primes, Math.toIntExact(minR));
        final int first = location >= 0 ? location : -location - 1;
        for (int k = first; k < primes.length; ++k) {
          final long value = pq + sum * primes[k];
          if (value > upper) {
            break;
          }
          ++mCounts[(int) (value / 4) - mStart];
        }
      }
    }
  }

  private int count(final long n) {
    if (n < 27 || (n & 3) != 3) {
      return 0;
    }
    // All sums of three pairwise products of odd integers are 3 modulo 4.
    final int index = Math.toIntExact(n / 4);
    if (index - mStart >= mCounts.length) {
      extend(index);
    }
    return mCounts[index - mStart];
  }

  @Override
  public Z next() {
    while (true) {
      final long n = mArgument;
      mArgument = Math.addExact(mArgument, mStride);
      if (!mFilter) {
        return Z.valueOf(count(n));
      }
      if ((!mPrimeOnly || mPrime.isPrime(n)) && (count(n) != 0) == mRepresented) {
        return Z.valueOf(n);
      }
    }
  }
}
