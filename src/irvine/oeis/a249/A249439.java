package irvine.oeis.a249;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A249439 Record values in A249442.
 * @author Gregory Morse
 */
public class A249439 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final boolean mFirstPrime;
  private final boolean mPositions;
  private long mN = -1;
  private long mRecord = 0;

  /**
   * Construct a record sequence.
   * @param firstPrime restrict to the smallest prime with a square divisor
   * @param positions return row indices instead of column indices
   */
  protected A249439(final boolean firstPrime, final boolean positions) {
    mFirstPrime = firstPrime;
    mPositions = positions;
  }

  /** Construct the sequence. */
  public A249439() {
    this(false, false);
  }

  private long stride() {
    // For e = v_p(n+1), the first column with two borrows is at most
    // (p^2-1)*p^e. If this bound is <= the record, p^(e+2) <= n
    // since n >= twice the record. Hence a new record needs larger e.
    long step = 1;
    for (long p = 2; p * p - 1 <= mRecord; p = mPrime.nextPrime(p)) {
      for (long bound = p * p - 1; bound <= mRecord; bound = Math.multiplyExact(bound, p)) {
        step = Math.multiplyExact(step, p);
      }
      if (mFirstPrime) {
        break;
      }
    }
    return step;
  }

  private long candidate() {
    long best = Long.MAX_VALUE;
    for (long p = 2; p <= mN / p; p = mPrime.nextPrime(p)) {
      final long k = A249441.column(mN, p);
      if (k != 0) {
        if (mFirstPrime || k <= mRecord) {
          return k;
        }
        best = Math.min(best, k);
      }
    }
    return best == Long.MAX_VALUE ? 0 : best;
  }

  @Override
  public Z next() {
    if (mN < 0) {
      mN = 0;
      return Z.ZERO;
    }
    final long step = stride();
    while (true) {
      mN = Math.addExact(mN, step - (mN + 1) % step);
      final long k = candidate();
      if (k > mRecord) {
        mRecord = k;
        return Z.valueOf(mPositions ? mN : k);
      }
    }
  }
}
