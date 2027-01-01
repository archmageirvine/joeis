package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Positions of powers of a squarefree base among smooth numbers.
 * @author Gregory Morse
 */
public class SmoothPowerRankSequence extends Sequence0 {

  private final int mBase;
  private final int[] mPrimes;
  private final List<Z> mThrees = new ArrayList<>();
  private Z mLimit = Z.ONE;
  private Z mRank = Z.ZERO;

  /**
   * Construct the sequence.
   * @param base squarefree product of some of the specified primes
   * @param primes increasing allowed primes beginning with 2 and 3
   */
  protected SmoothPowerRankSequence(final int base, final int... primes) {
    mBase = base;
    mPrimes = primes.clone();
    mThrees.add(Z.ONE);
  }

  private Z count(final Z limit, final int k, final int omit) {
    if (k == omit) {
      return count(limit, k - 1, omit);
    }
    if (k == 0) {
      return Z.valueOf(limit.bitLength());
    }
    if (k == 1 && omit == 0) {
      final int pos = Collections.binarySearch(mThrees, limit);
      return Z.valueOf(pos < 0 ? -pos - 1 : pos + 1);
    }
    Z sum = Z.ZERO;
    for (Z t = limit; !t.isZero(); t = t.divide(mPrimes[k])) {
      sum = sum.add(count(t, k - 1, omit));
    }
    return sum;
  }

  @Override
  public Z next() {
    // Multiples of the base contribute the previous rank. Classify
    // the rest by the first prime of the base which does not divide them.
    Z bound = mLimit;
    for (int k = 0; k < mPrimes.length && !bound.isZero(); ++k) {
      if (mBase % mPrimes[k] == 0) {
        if (k == 0) {
          while (mThrees.get(mThrees.size() - 1).compareTo(bound) < 0) {
            mThrees.add(mThrees.get(mThrees.size() - 1).multiply(3));
          }
        }
        mRank = mRank.add(count(bound, mPrimes.length - 1, k));
        bound = bound.divide(mPrimes[k]);
      }
    }
    mLimit = mLimit.multiply(mBase);
    return mRank;
  }
}
