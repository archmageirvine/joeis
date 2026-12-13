package irvine.oeis.a391;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A391331 Odd semiprimes k = p*q such that k = A325820(p,q), with p, q primes &gt; 3, and A325820 is the carryless base-3 multiplication.
 * @author Gregory Morse
 */
public class A391331 extends Sequence1 {

  private final class Search {
    private final Z mP;
    private final String mDigits;
    private final String mLo;
    private final String mHi;
    private final int[] mCoefficients;
    private final List<Z> mOut;

    private Search(final Z p, final Z lo, final Z hi, final List<Z> out) {
      mP = p;
      mDigits = p.toString(3);
      mLo = lo.toString(3);
      mHi = hi.toString(3);
      mCoefficients = new int[mDigits.length() + mHi.length() - 1];
      mOut = out;
    }

    private void collect(final int k, final Z prefix, final boolean lowerTight, final boolean upperTight) {
      if (k < 0) {
        if (mPrime.isPrime(prefix)) {
          mOut.add(mP.multiply(prefix));
        }
        return;
      }
      final int lower = lowerTight ? digit(mLo, k) : 0;
      final int upper = upperTight ? digit(mHi, k) : 2;
      for (int d = lower; d <= upper; ++d) {
        int j = 0;
        while (j < mDigits.length() && mCoefficients[k + j] + d * digit(mDigits, j) < 3) {
          ++j;
        }
        if (j == mDigits.length()) {
          for (int t = 0; t < mDigits.length(); ++t) {
            mCoefficients[k + t] += d * digit(mDigits, t);
          }
          collect(k - 1, prefix.multiply(3).add(d), lowerTight && d == lower, upperTight && d == upper);
          for (int t = 0; t < mDigits.length(); ++t) {
            mCoefficients[k + t] -= d * digit(mDigits, t);
          }
        }
      }
    }

    private void collect() {
      collect(mHi.length() - 1, Z.ZERO, true, true);
    }
  }

  private final Fast mPrime = new Fast();
  private Iterator<Z> mValues = Collections.emptyIterator();
  private Z mUpper = Z.ZERO;

  private static int digit(final String s, final int k) {
    return k >= s.length() ? 0 : s.charAt(s.length() - 1 - k) - '0';
  }

  @Override
  public Z next() {
    while (!mValues.hasNext()) {
      final Z lower = mUpper;
      mUpper = lower.isZero() ? Z.valueOf(512) : lower.multiply2();
      final List<Z> values = new ArrayList<>();
      for (Z p = Z.FIVE; p.square().compareTo(mUpper) <= 0; p = mPrime.nextPrime(p)) {
        final Z lo = lower.divide(p).add(1).max(p);
        final Z hi = mUpper.divide(p);
        if (lo.compareTo(hi) <= 0) {
          // Ordinary and carryless multiplication agree exactly when
          // every unreduced ternary coefficient is at most 2.
          new Search(p, lo, hi, values).collect();
        }
      }
      Collections.sort(values);
      mValues = values.iterator();
    }
    return mValues.next();
  }
}
