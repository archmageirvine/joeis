package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;
import irvine.oeis.a007.A007916;

/**
 * Statistics of runs or anti-runs of the non-perfect-powers.
 * @author Gregory Morse
 */
public class NonPowerRunSequence extends Sequence1 {

  /** Statistic of the run. */
  protected enum Statistic {
    /** Number of terms. */
    LENGTH,
    /** First term. */
    MIN,
    /** Last term. */
    MAX,
    /** Sum of the terms. */
    SUM,
    /** Position of the final term among all non-perfect-powers. */
    POSITION
  }

  private final boolean mAnti;
  private final Statistic mStatistic;
  private final Sequence mSource;
  private Z mHead;
  private Z mPosition = Z.ZERO;

  /**
   * Construct the sequence.
   * @param anti true for runs of differences greater than one
   * @param statistic value to return for each run
   */
  protected NonPowerRunSequence(final boolean anti, final Statistic statistic) {
    mAnti = anti;
    mStatistic = statistic;
    mSource = anti ? new A007916() : new A001597();
    mHead = mSource.next();
  }

  @Override
  public Z next() {
    final Z first;
    final Z last;
    final Z length;
    final Z sum;
    if (mAnti) {
      first = mHead;
      Z total = Z.ZERO;
      Z count = Z.ZERO;
      Z x;
      do {
        x = mHead;
        total = total.add(x);
        count = count.add(1);
        mHead = mSource.next();
      } while (!mHead.subtract(x).equals(Z.ONE));
      last = x;
      length = count;
      sum = total;
    } else {
      Z p;
      do {
        p = mHead;
        mHead = mSource.next();
      } while (mHead.subtract(p).equals(Z.ONE));
      first = p.add(1);
      last = mHead.subtract(1);
      length = last.subtract(p);
      sum = mStatistic == Statistic.SUM ? first.add(last).multiply(length).divide2() : Z.ZERO;
    }
    mPosition = mPosition.add(length);
    switch (mStatistic) {
      case LENGTH:
        return length;
      case MIN:
        return first;
      case MAX:
        return last;
      case SUM:
        return sum;
      default:
        return mPosition;
    }
  }
}
