package irvine.oeis.a336;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.factor.util.DivisorSumSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A336435 a(n) is the least k such that A069230(k) = n.
 * @author Gregory Morse
 */
public class A336435 extends Sequence0 {

  private static final int BLOCK = 1 << 15;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(BLOCK);
  private final Fast mPrime = new Fast();
  private final Map<Integer, Long> mFirst = new HashMap<>();
  private int mN = -1;
  private long mStart = 1;

  private void sieve() {
    mSieve.sieve(mStart);
    final int[] end = new int[BLOCK];
    int max = 0;
    for (int j = 0; j < BLOCK; ++j) {
      final long t = mSieve.tau(j);
      end[j] = Math.toIntExact(j + t * t - 1);
      max = Math.max(max, end[j]);
    }
    // Count primes in overlapping intervals (k, k + tau(k)^2) by prefix sums.
    final int[] pi = new int[max + 1];
    for (long p = mPrime.nextPrime(mStart); p <= mStart + max; p = mPrime.nextPrime(p)) {
      pi[(int) (p - mStart)] = 1;
    }
    for (int j = 1; j <= max; ++j) {
      pi[j] += pi[j - 1];
    }
    for (int j = 0; j < BLOCK; ++j) {
      final int count = pi[end[j]] - pi[j];
      if (count >= mN) {
        mFirst.putIfAbsent(count, mStart + j);
      }
    }
    mStart += BLOCK;
  }

  @Override
  public Z next() {
    ++mN;
    while (!mFirst.containsKey(mN)) {
      sieve();
    }
    return Z.valueOf(mFirst.remove(mN));
  }
}
