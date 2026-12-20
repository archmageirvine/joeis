package irvine.oeis.a137;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A137599 Numbers n such that sigma(n)=reversal(n)-1.
 * @author Georg Fischer
 */
public class A137599 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mTerms = new TreeSet<>();
  private final int[][] mFirst = new int[99][99];
  private final int[] mStep = new int[99];
  private long mScale = 1;
  private long mLimit;
  private int mMultiplier = 1;

  /** Construct the sequence. */
  public A137599() {
    // Solutions of a*p = b (mod 99) form one arithmetic progression, if any.
    for (int a = 0; a < 99; ++a) {
      mStep[a] = 99 / Functions.GCD.i(a, 99);
      for (int p = 1; p <= mStep[a]; ++p) {
        mFirst[a][a * p % 99] = p;
      }
    }
  }

  private void single(final long m, final long sigma, final long last, final long bound) {
    // Reversal preserves residues modulo 9, and multiplies them by (-1)^(digits-1)
    // modulo 11. For n = m*p this gives multiplier*m*p = sigma*(p+1)+1 (mod 99).
    final int a = Math.floorMod(mMultiplier * (m % 99) - sigma, 99);
    final int first = mFirst[a][(int) ((sigma + 1) % 99)];
    if (first != 0) {
      final long step = mStep[a];
      final long lo = Math.max(last, (mScale - 1) / m);
      for (long p = lo + 1 + Math.floorMod(first - lo - 1, step); p < bound; p += step) {
        if ((p & 1) != 0) {
          final long n = m * p;
          final long rev = sigma * (p + 1) + 1;
          if (n % 10 == rev / mScale && Functions.REVERSE.l(n) == rev && mPrime.isPrime(p)) {
            mTerms.add(n);
          }
        }
      }
    }
  }

  private void search(final long m, final long sigma, final long last) {
    final long bound = mLimit / sigma;
    // A prime n cannot work: n+2 and n differ modulo 9. Thus a single last prime is odd.
    if (m > 1) {
      single(m, sigma, last, bound);
    }
    // A repeated prime or one followed by a larger prime requires p^2 <= bound.
    for (long p = mPrime.nextPrime(last); p <= bound / p; p = mPrime.nextPrime(p)) {
      long n = m;
      long sum = 1;
      while (sum <= (bound - 1) / p) {
        sum = sum * p + 1;
        n *= p;
        final long s = sigma * sum;
        if (sum > p + 1 && n >= mScale && Functions.REVERSE.l(n) == s + 1) {
          mTerms.add(n);
        }
        if (mLimit / s > p) {
          search(n, s, p);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      mLimit = Math.multiplyExact(mScale, 10) - 2;
      search(1, 1, 1);
      mScale *= 10;
      mMultiplier = 11 - mMultiplier;
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
