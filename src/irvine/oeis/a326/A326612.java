package irvine.oeis.a326;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326612 Indices where A001175 (Pisano period) sets a new record value.
 * @author Gregory Morse
 */
public class A326612 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 14;
  private final Fast mPrime = new Fast();
  private final Map<Long, Long> mPeriods = new HashMap<>();
  private final long[] mUnfactored = new long[BLOCK_SIZE];
  private final long[] mPeriod = new long[BLOCK_SIZE];
  private long mN = 0;
  private long mBest = 0;

  private static long lcm(final long a, final long b) {
    return Math.multiplyExact(a / Functions.GCD.l(a, b), b);
  }

  private long exactPeriod(final long n) {
    return n <= 1 << 18 ? mPeriods.computeIfAbsent(n, k -> QuadraticFibonacci.period(1, Z.valueOf(k)).longValueExact())
      : QuadraticFibonacci.period(1, Z.valueOf(n)).longValueExact();
  }

  private void sieve(final long start) {
    final long end = Math.addExact(start, BLOCK_SIZE - 1);
    for (int k = 0; k < BLOCK_SIZE; ++k) {
      mUnfactored[k] = start + k;
      mPeriod[k] = 1;
    }
    for (long p = 2; p <= end / p; p = mPrime.nextPrime(p)) {
      final long remainder = start % p;
      for (long j = remainder == 0 ? 0 : p - remainder; j < BLOCK_SIZE; j += p) {
        final int k = (int) j;
        long tail = mUnfactored[k] / p;
        long primePower = p;
        while (tail % p == 0) {
          tail /= p;
          primePower *= p;
        }
        mUnfactored[k] = tail;
        mPeriod[k] = lcm(mPeriod[k], exactPeriod(primePower));
      }
    }
  }

  private static long primeBound(final long p) {
    if (p == 2) {
      return 3;
    }
    if (p == 5) {
      return 20;
    }
    final long residue = p % 5;
    // Both companion eigenvalues have order dividing p-1 if split, or
    // 2*(p+1) if conjugate, since their product is -1.
    return residue == 1 || residue == 4 ? p - 1 : Math.multiplyExact(2, Math.addExact(p, 1));
  }

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN & (BLOCK_SIZE - 1));
      ++mN;
      if (k == 0) {
        sieve(mN);
      }
      final long p = mUnfactored[k];
      final long small = mPeriod[k];
      final long period;
      if (p == 1) {
        period = small;
      } else {
        if (lcm(small, primeBound(p)) <= mBest) {
          continue;
        }
        period = lcm(small, exactPeriod(p));
      }
      if (period > mBest) {
        mBest = period;
        return Z.valueOf(mN);
      }
    }
  }
}
