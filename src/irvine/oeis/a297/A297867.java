package irvine.oeis.a297;

import java.util.stream.LongStream;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A297867 3-powerful numbers that can be written as the sum of two coprime 3-powerful numbers.
 * @author Georg Fischer
 */
public class A297867 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mLimit = 1;
  private long[] mFull = new long[0];
  private int mN = 0;

  // Append successive prime powers in increasing order of their primes.
  private void generate(final LongStream.Builder full, final long n, final long prev) {
    full.add(n);
    final long bound = mLimit / n;
    for (long p = mPrime.nextPrime(prev); p <= bound / p / p; p = mPrime.nextPrime(p)) {
      long t = n * p * p * p;
      while (true) {
        generate(full, t, p);
        if (t > mLimit / p) {
          break;
        }
        t *= p;
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (mN == mFull.length) {
        mLimit = Math.multiplyExact(mLimit, 8);
        final LongStream.Builder full = LongStream.builder();
        generate(full, 1, 1);
        mFull = full.build().sorted().toArray();
      }
      final long n = mFull[mN++];
      int i = 0;
      int j = mN - 2;
      while (i < j) {
        final long diff = n - mFull[j];
        if (mFull[i] < diff) {
          ++i;
        } else {
          if (mFull[i] == diff && Functions.GCD.l(diff, n) == 1) {
            return Z.valueOf(n);
          }
          --j;
        }
      }
    }
  }
}
