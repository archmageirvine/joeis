package irvine.oeis;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.a262.A262693;

/**
 * Statistics of finite branches of the divisor subtraction tree.
 * @author Gregory Morse
 */
public class DivisorSubtractionBranches extends Sequence0 {

  /** Statistic of the subtree rooted at each integer off the trunk. */
  public enum Statistic {
    /** Greatest vertex. */
    MAXIMUM,
    /** Height in vertices. */
    HEIGHT,
    /** Number of terminal vertices. */
    LEAVES,
    /** Number of vertices. */
    SIZE
  }

  private final Statistic mStatistic;
  private final A262693 mTrunk = new A262693();
  private int[] mValues = new int[0];
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param statistic branch statistic
   */
  public DivisorSubtractionBranches(final Statistic statistic) {
    mStatistic = statistic;
  }

  private void extend() {
    final int limit = Math.max(1024, Math.multiplyExact(mValues.length, 2));
    mValues = new int[limit];
    final SegmentedMultiplicativeSieve sieve = new SegmentedMultiplicativeSieve(limit, (p, e) -> e + 1);
    sieve.sieve(1, 1);
    // An unseen child x >= limit has parent at least limit - 2 sqrt(limit).
    // Propagate uncertainty all the way back to its possible ancestors.
    final int boundary = limit - (int) Math.sqrt(4L * limit);
    for (int k = limit - 1; k > 0; --k) {
      final int parent = k - (int) sieve.value(k - 1);
      if (k >= boundary || mValues[k] < 0) {
        mValues[k] = -1;
        mValues[parent] = -1;
      } else {
        if (mStatistic == Statistic.MAXIMUM) {
          mValues[k] = Math.max(k, mValues[k]);
        } else if (mStatistic != Statistic.LEAVES || mValues[k] == 0) {
          ++mValues[k];
        }
        if (mValues[parent] >= 0) {
          if (mStatistic == Statistic.LEAVES || mStatistic == Statistic.SIZE) {
            mValues[parent] += mValues[k];
          } else {
            mValues[parent] = Math.max(mValues[parent], mValues[k]);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    if (mTrunk.next().isOne()) {
      return Z.ZERO;
    }
    while (mN >= mValues.length || mValues[mN] < 0) {
      extend();
    }
    return Z.valueOf(mValues[mN]);
  }
}
