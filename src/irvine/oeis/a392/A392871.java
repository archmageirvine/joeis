package irvine.oeis.a392;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A392871 Numbers k such that k == 1 mod A117366(k), where A117366(n) gives the smallest prime greater than the largest prime dividing n.
 * @author Gregory Morse
 */
public class A392871 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final Fast mPrime = new Fast();
  private final long[] mRest = new long[BLOCK_SIZE];
  private final long[] mGreatest = new long[BLOCK_SIZE];
  private long mStart = 1 - BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;

  private void sieve() {
    mStart = Math.addExact(mStart, BLOCK_SIZE);
    final long end = Math.addExact(mStart, BLOCK_SIZE - 1);
    Arrays.fill(mGreatest, 1);
    for (int k = 0; k < BLOCK_SIZE; ++k) {
      mRest[k] = mStart + k;
    }
    for (long p = 2; p <= end / p; p = mPrime.nextPrime(p)) {
      for (long j = (p - mStart % p) % p; j < BLOCK_SIZE; j += p) {
        final int k = (int) j;
        mGreatest[k] = p;
        do {
          mRest[k] /= p;
        } while (mRest[k] % p == 0);
      }
    }
    // Any remaining factor is prime and exceeds the sieved factors.
    mPosition = 0;
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == BLOCK_SIZE) {
        sieve();
      }
      final long n = mStart + mPosition;
      final long p = Math.max(mRest[mPosition], mGreatest[mPosition]);
      ++mPosition;
      if ((n == 1 || p != n) && n % mPrime.nextPrime(p) == 1) {
        return Z.valueOf(n);
      }
    }
  }
}
