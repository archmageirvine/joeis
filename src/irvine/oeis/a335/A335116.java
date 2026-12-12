package irvine.oeis.a335;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A335116 Where records occur in A304480.
 * @author Gregory Morse
 */
public class A335116 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 19;
  private final Fast mPrime = new Fast();
  private final DynamicLongArray mPrimes = new DynamicLongArray();
  private final long[] mSmall = new long[BLOCK_SIZE];
  private final Z[] mLarge = new Z[BLOCK_SIZE];
  private long mP = 3;
  private long mStart = 1 - BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;
  private int mPrefix = 0;
  private long mRecord = 2;
  private Z mLargeRecord = null;

  private void sieve() {
    mStart += BLOCK_SIZE;
    final long last = mStart + BLOCK_SIZE - 1;
    Arrays.fill(mLarge, null);
    for (int j = 0; j < BLOCK_SIZE; ++j) {
      final int exponent = Long.numberOfTrailingZeros(mStart + j) + 3;
      if (exponent >= Long.SIZE - 1) {
        mLarge[j] = Z.ONE.shiftLeft(exponent);
      } else {
        mSmall[j] = 1L << exponent;
      }
    }
    while ((mP - 1) / 2 <= last) {
      mPrimes.set(mPrimes.length(), mP);
      mP = mPrime.nextPrime(mP);
    }
    // At index k the product is the largest m for which lambda(m)
    // divides 2*k. An odd prime contributes p for each
    // (p-1)*p^j/2 that divides k.
    for (int i = 0; i < mPrimes.length(); ++i) {
      final long p = mPrimes.get(i);
      final long limit = Long.MAX_VALUE / p;
      for (long step = (p - 1) / 2; step <= last;) {
        for (long k = mStart + (step - 1 - (mStart - 1) % step); k <= last; k += step) {
          final int j = (int) (k - mStart);
          if (mLarge[j] != null) {
            mLarge[j] = mLarge[j].multiply(p);
          } else if (mSmall[j] > limit) {
            mLarge[j] = Z.valueOf(mSmall[j]).multiply(p);
          } else {
            mSmall[j] *= p;
          }
        }
        if (step > last / p) {
          break;
        }
        step *= p;
      }
    }
    mPosition = 0;
  }

  @Override
  public Z next() {
    if (mPrefix < 2) {
      // The records for thresholds 1 and 2 precede the even exponents.
      return Z.valueOf(++mPrefix);
    }
    while (true) {
      if (mPosition == BLOCK_SIZE) {
        sieve();
      }
      final int i = mPosition++;
      final Z value = mLarge[i];
      if (value != null ? mLargeRecord == null || value.compareTo(mLargeRecord) > 0
                        : mLargeRecord == null && mSmall[i] > mRecord) {
        // A new record cannot come from a proper divisor of 2*k,
        // as that exponent was already considered.
        mLargeRecord = value;
        mRecord = mSmall[i];
        return Z.valueOf(mStart + i).multiply2().add(1);
      }
    }
  }
}
