package irvine.oeis.prime;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * Prime levels defined by the remainder giving the next prime gap.
 * @author Gregory Morse
 */
public class PrimeGapLevelSequence extends Sequence1 {
  private final A000040 mPrimes = new A000040();
  private Z mP = mPrimes.next();
  private final Z[] mHistory;
  private int mCursor = 0;

  /**
   * Construct the prime level sequence or the subsequence for a fixed prime lag.
   * @param lag zero to return all levels, otherwise the lag of the required prime level
   */
  public PrimeGapLevelSequence(final int lag) {
    mHistory = new Z[lag];
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = mP;
      mP = mPrimes.next();
      final Z gap = mP.subtract(p);
      // If p mod k = gap, k divides p - gap and exceeds gap.
      final Z level = p.subtract(gap);
      if (mHistory.length == 0) {
        return level.compareTo(gap) > 0 ? level : Z.ZERO;
      }
      final Z old = mHistory[mCursor];
      mHistory[mCursor] = p;
      if (++mCursor == mHistory.length) {
        mCursor = 0;
      }
      if (level.equals(old) && level.compareTo(gap) > 0) {
        return p;
      }
    }
  }
}
