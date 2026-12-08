package irvine.oeis.a096;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Counts prime powers in the interval of radius ceiling(log(n)) around n.
 * @author Gregory Morse
 */
class PrimePowerNeighborhood extends Sequence1 {

  private static final int SHIFT = 15;
  private static final int SIZE = 1 << SHIFT;
  private static final long MASK = SIZE - 1L;
  private final Fast mPrime = new Fast();
  private final BitSet[] mFlags = {new BitSet(SIZE), new BitSet(SIZE)};
  private final long[] mStarts = {-1, -1};
  private long mN = 0;
  private long mLower = 2;
  private long mUpper = 1;
  private long mLastCenter = 1;
  private int mRadius = 0;
  private int mCount = 0;

  // The precision contract is |approx*2^-k - exp(r)| < 2^-k.
  // An integer r > 0 has transcendental exp(r), so the bounds
  // eventually lie strictly between the same consecutive integers.
  static long floorExp(final int r) {
    if (r == 0) {
      return 1;
    }
    final CR value = CR.valueOf(r).exp();
    for (int k = 16; ; k *= 2) {
      final Z approx = value.getApprox(-k);
      final Z lo = approx.subtract(1).shiftRight(k);
      if (lo.equals(approx.add(1).shiftRight(k))) {
        return lo.compareTo(Z.valueOf(Long.MAX_VALUE)) < 0 ? lo.longValueExact() : Long.MAX_VALUE;
      }
    }
  }

  private void sieve(final long start, final int bank) {
    final BitSet flags = mFlags[bank];
    flags.set(0, SIZE);
    final long end = start + MASK;
    if (start == 0) {
      flags.clear(0, 2);
    }
    for (long p = 2; p <= end / p; p = mPrime.nextPrime(p)) {
      final long first = Math.max(p * p - start, (p - start % p) % p);
      for (long offset = first; offset < SIZE; offset += p) {
        flags.clear((int) offset);
      }
    }
    // The sieve leaves primes. Restore powers p^e with e >= 2.
    for (long p = 2; p <= end / p; p = mPrime.nextPrime(p)) {
      long power = p * p;
      while (true) {
        if (power >= start) {
          flags.set((int) (power - start));
        }
        if (power > end / p) {
          break;
        }
        power *= p;
      }
    }
    mStarts[bank] = start;
  }

  private boolean contains(final long n) {
    final long start = n & ~MASK;
    final int bank = (int) (n >>> SHIFT & 1);
    if (mStarts[bank] != start) {
      sieve(start, bank);
    }
    return mFlags[bank].get((int) (n & MASK));
  }

  @Override
  public Z next() {
    mN = Math.incrementExact(mN);
    if (mN > mLastCenter) {
      mLastCenter = floorExp(++mRadius);
    }
    final long lower = Math.max(2, mN - mRadius);
    final long upper = Math.addExact(mN, mRadius);
    while (mUpper < upper) {
      if (contains(++mUpper)) {
        ++mCount;
      }
    }
    while (mLower < lower) {
      if (contains(mLower++)) {
        --mCount;
      }
    }
    return Z.valueOf(mCount);
  }
}
