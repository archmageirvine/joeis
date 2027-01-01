package irvine.oeis.a378;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378896 Numbers k such that k - p^2 is squarefree for every prime p &lt; sqrt(k).
 * @author Gregory Morse
 */
public class A378896 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final BitSet mExcluded = new BitSet();
  private long mN = 0;
  private int mLimit = 1;

  private void extend() {
    final int limit = Math.multiplyExact(mLimit, 2);
    for (long p = 2; p * p < limit; p = mPrime.nextPrime(p)) {
      final long square = p * p;
      for (long k = ((mLimit + square - 1) / square) * square; k < limit; k += square) {
        mExcluded.set((int) k);
      }
    }
    mLimit = limit;
  }

  private boolean is(final long n) {
    for (long p = 2; p <= (n - 1) / p; p = mPrime.nextPrime(p)) {
      final long k = n - p * p;
      if (k < mLimit ? mExcluded.get((int) k) : !Predicates.SQUARE_FREE.is(k)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      if (++mN == mLimit && mLimit < 1 << 26) {
        extend();
      }
    } while (!is(mN));
    return Z.valueOf(mN);
  }
}
