package irvine.oeis.a391;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A391864 Numbers k such that A003415(k) == A276085(k) (mod 2310), where A003415 is the arithmetic derivative and A276085 is the primorial base log-function.
 * @author Gregory Morse
 */
public class A391864 extends Sequence1 {

  private static final int SIZE = 1 << 15;
  private final int mModulus;
  private final long[] mRemaining = new long[SIZE];
  private final long[] mDiff = new long[SIZE];
  private final Fast mPrime = new Fast();
  private final Map<Long, Long> mLog = new HashMap<>();
  private long mProduct = 1;
  private long mNextPrime = 2;
  private long mStart = 1;
  private int mIndex = SIZE;

  protected A391864(final int modulus) {
    mModulus = modulus;
  }

  /** Construct the sequence. */
  public A391864() {
    this(2310);
  }

  private long log(final long p) {
    // At a prime the primorial log is the product of all smaller primes.
    while (mProduct != 0 && mNextPrime <= p) {
      mLog.put(mNextPrime, mProduct);
      mProduct = mProduct * (mNextPrime % mModulus) % mModulus;
      mNextPrime = mPrime.nextPrime(mNextPrime);
    }
    return p >= mNextPrime ? 0 : mLog.get(p);
  }

  private void sieve() {
    final long end = Math.addExact(mStart, SIZE - 1);
    for (int i = 0; i < SIZE; ++i) {
      mRemaining[i] = mStart + i;
      mDiff[i] = 0;
    }
    final long limit = Functions.SQRT.l(end);
    for (long p = 2; p <= limit; p = mPrime.nextPrime(p)) {
      final long b = log(p);
      for (long j = (p - mStart % p) % p; j < SIZE; j += p) {
        final int i = (int) j;
        // Each occurrence of p contributes n/p to the arithmetic derivative.
        final long delta = (mStart + i) / p % mModulus - b;
        do {
          mDiff[i] += delta;
          mRemaining[i] /= p;
        } while (mRemaining[i] % p == 0);
      }
    }
    for (int i = 0; i < SIZE; ++i) {
      final long p = mRemaining[i];
      if (p > 1) {
        mDiff[i] += (mStart + i) / p % mModulus - log(p);
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == SIZE) {
        sieve();
        mIndex = 0;
      }
      final int i = mIndex++;
      final long n = mStart + i;
      if (mIndex == SIZE) {
        mStart = Math.addExact(mStart, SIZE);
      }
      if (mDiff[i] % mModulus == 0) {
        return Z.valueOf(n);
      }
    }
  }
}
