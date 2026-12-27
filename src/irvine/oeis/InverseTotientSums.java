package irvine.oeis;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Sums of inverse totients in successive blocks, for dense searches in A215240.
 * @author Gregory Morse
 */
public class InverseTotientSums extends Sequence1 {

  private long[] mSums = new long[0];
  private int[] mPrimes = new int[0];
  private int mN = 0;
  private int mLimit = 0;
  private int mStart = 0;

  // Adjoin prime powers in increasing prime order, so each m occurs just once.
  private void generate(final int start, final int phi, final long m, final int limit) {
    if (phi >= mStart) {
      final int j = phi / 2 - mStart / 2;
      mSums[j] = Math.addExact(mSums[j], m);
    }
    final int max = limit / phi + 1;
    for (int k = start; k < mPrimes.length && mPrimes[k] <= max; ++k) {
      final int p = mPrimes[k];
      int t = phi * (p - 1);
      long v = m * p;
      while (true) {
        generate(k + 1, t, v, limit);
        if (t > limit / p) {
          break;
        }
        t *= p;
        v *= p;
      }
    }
  }

  private void fill(final int limit) {
    final Fast prime = new Fast();
    int[] primes = new int[16];
    int count = 0;
    for (long p = 2; p <= limit + 1L; p = prime.nextPrime(p)) {
      if (count == primes.length) {
        primes = Arrays.copyOf(primes, 2 * count);
      }
      primes[count++] = (int) p;
    }
    mPrimes = Arrays.copyOf(primes, count);
    mStart = mN;
    mLimit = limit;
    mSums = new long[limit / 2 - mStart / 2 + 1];
    generate(0, 1, 1, limit);
  }

  @Override
  public Z next() {
    if (++mN > 1 && (mN & 1) != 0) {
      return Z.ZERO;
    }
    if (mN > mLimit) {
      fill(mLimit == 0 ? 256 : Math.multiplyExact(2, mLimit));
    }
    return Z.valueOf(mSums[mN / 2 - mStart / 2]);
  }
}
