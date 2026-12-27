package irvine.oeis.a381;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381969 Primes p with the property that PreviousPrime(p) is a substring of p^2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A381969 extends LambdaSequence {

  private static final class Search {

    // The record gaps of A005250 (see A002386) bound consecutive prime
    // gaps by 674 up to 10^13; the next record starts at 13829048559701.
    private static final long LIMIT = 10000000000000L;
    private static final long GAP = 674;
    private final Fast mPrime = new Fast();
    private final TreeSet<Long> mHits = new TreeSet<>();
    private long mScale = 100;

    private void check(final long p, final long g) {
      final long q = p - g;
      if (q >= mScale / 10 && q < mScale && mPrime.isPrime(q) && mPrime.isPrime(p) && mPrime.prevPrime(p) == q) {
        mHits.add(p);
      }
    }

    // With b the place value of the substring, lift
    // floor(p^2/b) - p + g = 0 (mod m) one decimal place at a time.
    private void lift(final long b, final long p, final long g, final long m, final long carry) {
      if (m == mScale) {
        check(p, g);
        if (b == 1 && p < g) {
          check(p + m, g);
        }
        return;
      }
      final long step = b * m;
      for (long x = 0; x < 10 && p + x * step < mScale + GAP; ++x) {
        final long c = carry + x * (2 * p - b + x * step);
        if (c % 10 == 0) {
          lift(b, p + x * step, g, 10 * m, c / 10);
        }
      }
    }

    private void shortSuffix(final long b) {
      for (long p = 1; p < 1000 * b; p += 2) {
        if (p % 5 != 0) {
          final long diff = p * p / b - p;
          final long g = Math.floorMod(-diff, 1000L);
          if (g > 0 && g <= GAP && (g & 1) == 0) {
            lift(b, p, g, 1000, (diff + g) / 1000);
          }
        }
      }
    }

    // It suffices to search p > b/2: otherwise q <= p/2 <= g <= GAP,
    // but q has at least four digits.
    // For a prefix h before q = p - g, solve p^2 - bp - hMb in [-gb, (1-g)b).
    private void longSuffix(final long b) {
      for (long h = 0; h <= (mScale + 2 * GAP) / b + 1; ++h) {
        final double root = 0.5 * b + Math.sqrt(0.25 * b * b + (double) h * mScale * b);
        // Start above the root (roundoff below 1 here). Although individual
        // products can wrap, the residual near the root fits in a long.
        for (long p = (long) root + 1; p > b / 2; --p) {
          final long r = p * (p - b) - h * mScale * b;
          if (r < -GAP * b) {
            break;
          }
          if (r < 0 && (p & 1) != 0) {
            final long g = -Math.floorDiv(r, b);
            if ((g & 1) == 0) {
              check(p, g);
            }
          }
        }
      }
    }

    private Z find(final long index) {
      long n = index;
      while (mScale < LIMIT) {
        mScale *= 10;
        if (mScale == 1000) {
          for (long q = 2; q < mScale; q = mPrime.nextPrime(q)) {
            final long p = mPrime.nextPrime(q);
            if (Long.toString(p * p).contains(Long.toString(q))) {
              mHits.add(p);
            }
          }
        } else {
          for (long b = 1; b <= mScale; b *= 10) {
            if (10000 * b <= mScale / b) {
              shortSuffix(b);
            } else {
              longSuffix(b);
            }
          }
        }
        while (!mHits.isEmpty()) {
          final long p = mHits.pollFirst();
          if (--n == 0) {
            return Z.valueOf(p);
          }
        }
      }
      throw new UnsupportedOperationException("no further terms known");
    }
  }

  /**
   * Search using the known record gap bound.
   * @param n term index
   * @return the qualifying prime
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 3) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search().find(n);
  }

  /** Construct the sequence. */
  public A381969() {
    super(1, A381969::compute);
  }
}
