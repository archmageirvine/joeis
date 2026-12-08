package irvine.oeis.a265;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A265388 a(n) = gcd{k=1..n-1} binomial(2*n, 2*k), a(1) = 0.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A265388 extends Sequence1 {
  private static final int BLOCK_SIZE = 1 << 14;
  private final Fast mPrime = new Fast();
  private final Z[] mBlock = new Z[BLOCK_SIZE];
  private long mFirst = 0;
  private long mLast = 0;
  private long mN = 0;

  private void mark(final long n, final long p) {
    if (n >= mFirst && n <= mLast) {
      final int k = (int) (n - mFirst);
      mBlock[k] = mBlock[k].multiply(p);
    }
  }

  private void markPowers(final long p) {
    for (long a = 1; a <= mLast; a *= p) {
      final long limit = mLast / a;
      // Here a and b are powers of p. Exclude a=b=1, which gives n=1.
      for (long b = a == 1 ? p : 1; b / 2 + 1 <= limit; b *= p) {
        mark(a * (b / 2 + 1), p);
        if (b > (2 * limit - 1) / p) {
          break;
        }
      }
      if (a > mLast / p) {
        break;
      }
    }
  }

  private void fillBlock() {
    mFirst = mN;
    mLast = Math.addExact(mFirst, BLOCK_SIZE - 1);
    final long twice = Math.multiplyExact(mLast, 2);
    Arrays.fill(mBlock, Z.ONE);
    if (mFirst == 1) {
      mBlock[0] = Z.ZERO;
    }
    for (long q = Math.max(2, Long.highestOneBit(mFirst)); q <= mLast; q <<= 1) {
      mark(q, 2);
    }
    // Lucas gives an odd p precisely when 2*n is a sum of two powers
    // of p. Kummer shows that the exponent of each such prime is one.
    final long small = Functions.SQRT.l(twice);
    for (long p = 3; p <= small; p = mPrime.nextPrime(p)) {
      markPowers(p);
    }
    // If p^2 > 2*mLast, only n=p and n=(p+1)/2 can contribute.
    for (long p = mPrime.nextPrime(Math.max(small, mFirst - 1)); p <= mLast; p = mPrime.nextPrime(p)) {
      mark(p, p);
    }
    for (long p = mPrime.nextPrime(Math.max(small, 2 * mFirst - 2)); p < twice; p = mPrime.nextPrime(p)) {
      mark(p / 2 + 1, p);
    }
  }

  @Override
  public Z next() {
    if (++mN > mLast) {
      fillBlock();
    }
    return mBlock[(int) (mN - mFirst)];
  }
}
