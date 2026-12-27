package irvine.oeis.transform;

import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Statistics of greedy expansions in an increasing sequence starting at one.
 * @author Gregory Morse
 */
public class GreedyExpansionStatistic extends Sequence0 {
  /** Statistic of the greedy expansion. */
  protected enum Statistic {
    REMAINDER, SUM, SUPPORT, MAXIMUM
  }

  private final Sequence mSource;
  private final Statistic mStatistic;
  private final NavigableSet<Z> mBases = new TreeSet<>();
  private Z mNextBase;
  private Z mN = Z.NEG_ONE;

  /**
   * Construct the sequence.
   * @param source increasing sequence of positive denominations starting at one
   * @param statistic desired statistic
   */
  protected GreedyExpansionStatistic(final Sequence source, final Statistic statistic) {
    mSource = source;
    mStatistic = statistic;
    mNextBase = source.next();
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isZero()) {
      return Z.ZERO;
    }
    while (mNextBase != null && mNextBase.compareTo(mN) <= 0) {
      mBases.add(mNextBase);
      mNextBase = mSource.next();
    }
    if (mStatistic == Statistic.REMAINDER) {
      return mN.subtract(mBases.floor(mN));
    }
    Z r = mN;
    Z value = Z.ZERO;
    while (!r.isZero()) {
      final Z[] qr = r.divideAndRemainder(mBases.floor(r));
      switch (mStatistic) {
        case SUM:
          value = value.add(qr[0]);
          break;
        case SUPPORT:
          value = value.add(1);
          break;
        default:
          value = value.max(qr[0]);
          break;
      }
      r = qr[1];
    }
    return value;
  }
}
