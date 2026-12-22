package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Extract run lengths or strict local extrema from a sequence.
 * @author Gregory Morse
 */
public class NeighborStatisticSequence extends AbstractSequence {
  /** Statistic to return. */
  protected enum Statistic {
    /** Lengths of maximal strictly increasing runs. */
    INCREASING_RUN,
    /** Values at strict local maxima. */
    MAXIMUM,
    /** Indices of strict local maxima. */
    MAXIMUM_INDEX,
    /** Values at strict local minima. */
    MINIMUM,
    /** Indices of strict local minima. */
    MINIMUM_INDEX
  }

  private final Sequence mSource;
  private final Statistic mStatistic;
  private final boolean mFirstEndpoint;
  private long mIndex;
  private Z mLeft;
  private Z mMiddle;
  private boolean mStarted;

  /**
   * Construct the transform.
   * @param offset first result index
   * @param source source sequence
   * @param statistic output rule
   */
  protected NeighborStatisticSequence(final int offset, final Sequence source, final Statistic statistic) {
    this(offset, source, statistic, false);
  }

  /**
   * Construct the transform, optionally comparing the first endpoint with its single neighbor.
   * @param offset first result index
   * @param source source sequence
   * @param statistic output rule
   * @param firstEndpoint test the first endpoint when finding extrema
   */
  protected NeighborStatisticSequence(final int offset, final Sequence source, final Statistic statistic,
                                      final boolean firstEndpoint) {
    super(offset);
    mSource = source;
    mStatistic = statistic;
    mFirstEndpoint = firstEndpoint;
    mIndex = source.getOffset();
  }

  private boolean extremum(final int left, final int right) {
    return (mStatistic == Statistic.MAXIMUM || mStatistic == Statistic.MAXIMUM_INDEX)
      ? left > 0 && right > 0 : left < 0 && right < 0;
  }

  private Z output(final Z value, final long index) {
    return mStatistic == Statistic.MAXIMUM_INDEX || mStatistic == Statistic.MINIMUM_INDEX ? Z.valueOf(index) : value;
  }

  private Z increasingRun() {
    if (mMiddle == null) {
      return null;
    }
    long length = 1;
    while (true) {
      final Z value = mSource.next();
      final Z previous = mMiddle;
      mMiddle = value;
      if (value == null || value.compareTo(previous) <= 0) {
        return Z.valueOf(length);
      }
      ++length;
    }
  }

  @Override
  public Z next() {
    if (!mStarted) {
      mStarted = true;
      mMiddle = mSource.next();
      if (mStatistic != Statistic.INCREASING_RUN && mMiddle != null) {
        mLeft = mMiddle;
        mMiddle = mSource.next();
        ++mIndex;
        if (mFirstEndpoint && mMiddle != null) {
          final int cmp = mLeft.compareTo(mMiddle);
          if (extremum(cmp, cmp)) {
            return output(mLeft, mIndex - 1);
          }
        }
      }
    }
    if (mStatistic == Statistic.INCREASING_RUN) {
      return increasingRun();
    }
    while (mMiddle != null) {
      final Z right = mSource.next();
      final Z value = mMiddle;
      final Z left = mLeft;
      final long index = mIndex++;
      mLeft = value;
      mMiddle = right;
      if (right == null) {
        return null;
      }
      final int a = value.compareTo(left);
      final int b = value.compareTo(right);
      if (extremum(a, b)) {
        return output(value, index);
      }
    }
    return null;
  }
}
