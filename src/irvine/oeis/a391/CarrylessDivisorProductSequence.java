package irvine.oeis.a391;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a065.A065621;
import irvine.oeis.a325.A325565;

/**
 * Enumerate odd composites whose smaller divisors satisfy the cross-product condition.
 * @author Gregory Morse
 */
class CarrylessDivisorProductSequence extends Sequence1 {

  private static final long LONG_LIMIT = 1L << 62;
  private final Fast mPrimes = new Fast();
  private final A065621 mMultipliers = new A065621();
  private final TreeSet<Long> mReady = new TreeSet<>();
  private final int mMinFactors;
  private long mLimit = 0;
  private Z mLarge = Z.valueOf(LONG_LIMIT).subtract(1);

  CarrylessDivisorProductSequence(final int minFactors) {
    mMinFactors = minFactors;
  }

  private boolean matches(final Z n, final FactorSequence fs) {
    if (fs.bigOmega() < mMinFactors) {
      return false;
    }
    for (final Z d : fs.divisors()) {
      if (d.square().compareTo(n) <= 0 && !A325565.matches(n, d)) {
        return false;
      }
    }
    return true;
  }

  private final class Row {
    private final long mPrime;
    private final long mPolynomial;
    private final long mMin;
    private final long mMax;

    private Row(final long p, final long lo, final long hi) {
      mPrime = p;
      mPolynomial = mMultipliers.a(p).longValueExact();
      mMin = Math.max(p, (lo - 1) / p + 1);
      mMax = hi / p;
    }

    private void visit(final long q, final long bit, final long carry, final long tail) {
      if (bit > mMax) {
        if (q >= mMin && carry == tail) {
          final long value = mPrime * q;
          final Z n = Z.valueOf(value);
          final FactorSequence fs = Jaguar.factor(n);
          if (fs.leastPrimeFactor().equals(Z.valueOf(mPrime)) && matches(n, fs)) {
            mReady.add(value);
          }
        }
      } else if (((carry ^ tail) & 1) == 0) {
        visit(q, bit << 1, carry >>> 1, tail >>> 1);
        if (bit <= mMax - q) {
          visit(q + bit, bit << 1, (carry + mPrime) >>> 1, (tail ^ mPolynomial) >>> 1);
        }
      }
    }

    private void collect() {
      // Start with an odd cofactor. The least prime factor of any target
      // must satisfy the product condition since it is at most sqrt(n).
      visit(1, 2, mPrime >>> 1, mPolynomial >>> 1);
    }
  }

  @Override
  public Z next() {
    while (mReady.isEmpty()) {
      if (mLimit == LONG_LIMIT) {
        do {
          mLarge = mLarge.add(2);
        } while (!matches(mLarge, Jaguar.factor(mLarge)));
        return mLarge;
      }
      final long lo = mLimit + 1;
      mLimit = mLimit == 0 ? 16 : mLimit << 1;
      for (long p = 3; p <= mLimit / p; p = mPrimes.nextPrime(p)) {
        new Row(p, lo, mLimit).collect();
      }
    }
    return Z.valueOf(mReady.pollFirst());
  }
}
