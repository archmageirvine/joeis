package irvine.oeis.transform;

import java.util.Arrays;
import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Integers divisible by an additive digit weight summed over their divisors.
 * @author Gregory Morse
 */
public class DivisorDigitSumDivisibility extends Sequence1 {
  private final LongUnaryOperator mWeight;
  private final long[] mSums = new long[1 << 14];
  private int mIndex = mSums.length;
  private long mStart = 1L - mSums.length;

  /**
   * Construct a divisor-sum divisibility filter using a segmented sieve.
   * @param weight digit weight of a positive divisor
   */
  public DivisorDigitSumDivisibility(final LongUnaryOperator weight) {
    mWeight = weight;
  }

  private void sieve() {
    mStart = Math.addExact(mStart, mSums.length);
    final long end = Math.addExact(mStart, mSums.length - 1L);
    Arrays.fill(mSums, 0);
    for (long d = 1; d <= end / d; ++d) {
      final long value = mWeight.applyAsLong(d);
      long k = Math.max(d, (mStart - 1) / d + 1);
      for (long n = k * d; n <= end; n += d, ++k) {
        mSums[(int) (n - mStart)] += value + (d == k ? 0 : mWeight.applyAsLong(k));
      }
    }
    mIndex = 0;
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == mSums.length) {
        sieve();
      }
      final long n = mStart + mIndex;
      if (n % mSums[mIndex++] == 0) {
        return Z.valueOf(n);
      }
    }
  }
}
