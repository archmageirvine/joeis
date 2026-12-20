package irvine.oeis.a319;

import java.util.Arrays;
import java.util.stream.IntStream;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000396;

/**
 * A319008 Let k = A000396(n) be the n-th perfect number, a(n) is the least number m such that k*d*m + 1 is prime for all of the proper divisors d of k so their product is a Carmichael number.
 * @author Georg Fischer
 */
public class A319008 extends Sequence1 {

  private static final int LIMIT = 5000;
  private static final int[] WHEEL = {3, 5, 7, 11, 13, 17, 19, 23};
  private static final long STEP = Arrays.stream(WHEEL).asLongStream().reduce(1, (a, b) -> a * b);
  private final A000396 mPerfect = new A000396();

  private static boolean test(final Z[] factors, final long m) {
    for (final Z f : factors) {
      if (!f.multiply(m).add(1).isProbablePrime()) {
        return false;
      }
    }
    return true;
  }

  private static final class Sieve {
    private final Z[] mFactors;
    private final boolean[][] mBad = new boolean[LIMIT][];
    private final long[][] mMasks = new long[200][];
    private final int[] mSmall;
    private final int[] mLarge;
    private long mBest = Long.MAX_VALUE;

    private Sieve(final Z[] factors) {
      mFactors = factors;
      final Fast prime = new Fast();
      for (int p = 3; p < LIMIT; p = (int) prime.nextPrime(p)) {
        final boolean[] bad = new boolean[p];
        for (final Z f : factors) {
          final long a = f.mod(p);
          if (a != 0) {
            bad[(int) (p - LongUtils.modPow(a, p - 2, p))] = true;
          }
        }
        mBad[p] = bad;
        if (p > WHEEL[WHEEL.length - 1] && p < mMasks.length) {
          // A mask tests 64 consecutive members of a wheel progression.
          final long[] masks = new long[p];
          for (int r = 0; r < p; ++r) {
            for (int bit = 0; bit < Long.SIZE; ++bit) {
              if (!bad[(int) ((r + bit * STEP) % p)]) {
                masks[r] |= 1L << bit;
              }
            }
          }
          mMasks[p] = masks;
        }
      }
      mSmall = IntStream.range(0, mMasks.length).filter(p -> mMasks[p] != null).toArray();
      mLarge = IntStream.range(mMasks.length, LIMIT).filter(p -> mBad[p] != null).toArray();
    }

    private boolean passes(final long m) {
      for (final int p : mLarge) {
        if (mBad[p][(int) (m % p)]) {
          return false;
        }
      }
      return test(mFactors, m);
    }

    private void search(final int i, final long start, final long step, final long end) {
      if (i < WHEEL.length) {
        final int p = WHEEL[i];
        for (long m = start; m < start + p * step && m < mBest; m += step) {
          if (!mBad[p][(int) (m % p)]) {
            search(i + 1, m, step * p, end);
          }
        }
        return;
      }
      for (long base = start; base < end && base < mBest; base += Long.SIZE * STEP) {
        long bits = -1;
        for (final int p : mSmall) {
          bits &= mMasks[p][(int) (base % p)];
          if (bits == 0) {
            break;
          }
        }
        while (bits != 0) {
          final long m = base + Long.numberOfTrailingZeros(bits) * STEP;
          if (m >= mBest) {
            break;
          }
          if (passes(m)) {
            mBest = m;
            break;
          }
          bits &= bits - 1;
        }
      }
    }
  }

  @Override
  public Z next() {
    final Z k = mPerfect.next();
    final Z[] factors = Arrays.stream(Jaguar.factor(k).divisors()).filter(d -> !d.equals(k)).map(k::multiply).sorted().toArray(Z[]::new);
    // A small prime divisor could be the prime itself. Test these cases directly.
    for (long m = 1; m <= LIMIT; ++m) {
      if (test(factors, m)) {
        return Z.valueOf(m);
      }
    }
    final Sieve sieve = new Sieve(factors);
    long start = LIMIT + 1;
    for (long size = Long.SIZE * STEP; ; size = Math.multiplyExact(size, 16)) {
      final long end = Math.addExact(start, size);
      Math.addExact(end, Long.SIZE * STEP);
      sieve.search(0, start, 1, end);
      if (sieve.mBest != Long.MAX_VALUE) {
        return Z.valueOf(sieve.mBest);
      }
      start = end;
    }
  }
}
