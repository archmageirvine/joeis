package irvine.oeis.a083;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A083779 n-th row of the following triangle contains n even numbers such that every sum of n-1 of them + 1 is a prime. Sequence contains the triangle by rows.
 * @author Gregory Morse
 */
public class A083779 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final boolean mEven;
  private final boolean mPrimes;
  private final List<Z> mRow = new ArrayList<>();
  private Z mSum;
  private int mN = 0;
  private int mK = 0;

  protected A083779(final boolean even, final boolean primes) {
    mEven = even;
    mPrimes = primes;
  }

  /** Construct the sequence. */
  public A083779() {
    this(true, false);
  }

  // The chosen entries must miss at least one residue modulo every prime;
  // otherwise one of the complementary sums is necessarily composite.
  private boolean admissible(final Z candidate) {
    for (long p = 3; p <= mRow.size() + 1; p = mPrime.nextPrime(p)) {
      final boolean[] seen = new boolean[(int) p];
      seen[(int) candidate.mod(p)] = true;
      int count = 1;
      for (final Z v : mRow) {
        final int r = (int) v.mod(p);
        if (!seen[r]) {
          seen[r] = true;
          if (++count == p) {
            return false;
          }
        }
      }
    }
    return true;
  }

  private boolean valid(final Z sum) {
    for (final Z v : mRow) {
      if (!mPrime.isPrime(sum.subtract(v))) {
        return false;
      }
    }
    return true;
  }

  private Z last(final Z start) {
    // Sieve the possible final sums by the first few odd primes.
    final int wheel = mSum.compareTo(Z.valueOf(13)) > 0 ? 3 * 5 * 7 * 11 * 13 : 1;
    final boolean[] skip = new boolean[wheel];
    final Z first = mSum.add(start);
    if (wheel > 1) {
      for (int p = 3; p <= 13; p = (int) mPrime.nextPrime(p)) {
        for (final Z v : mRow) {
          final int r = (int) first.subtract(v).mod(p);
          for (int j = (p - r) * ((p + 1) / 2) % p; j < wheel; j += p) {
            skip[j] = true;
          }
        }
      }
    }
    for (Z base = first; ; base = base.add(2L * wheel)) {
      for (int j = 0; j < wheel; ++j) {
        if (!skip[j] && valid(base.add(2L * j))) {
          return base.add(2L * j).subtract(mSum);
        }
      }
    }
  }

  private void append() {
    final int k = mRow.size();
    // Apart from n=2 all entries have the same parity; for even n they must be even.
    Z v = k == 0 ? (mEven || (mN > 2 && (mN & 1) == 0) ? Z.TWO : Z.ONE) : mRow.get(k - 1).add(2);
    if (k == mN - 1 && k > 0) {
      v = last(!mEven && mN == 2 ? Z.TWO : v);
    } else {
      while (!admissible(v) || (k == mN - 2 && !mPrime.isPrime(mSum.add(v)))) {
        v = v.add(2);
      }
    }
    mRow.add(v);
    mSum = mSum.add(v);
  }

  @Override
  public Z next() {
    if (mK == mN) {
      ++mN;
      mK = 0;
      mRow.clear();
      mSum = Z.ONE;
    }
    while (mRow.size() <= (mPrimes ? mN - 1 : mK)) {
      append();
    }
    final Z v = mRow.get(mK++);
    return mPrimes ? (mN == 1 && !mEven ? Z.TWO : mSum.subtract(v)) : v;
  }
}
