package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Irregular rows of statistics of positive arithmetic-progression partitions.
 * @author Gregory Morse
 */
public class ProgressionPartitionStatistics extends Sequence1 {

  /** Statistic selected for each feasible length. */
  protected enum Statistic {
    LENGTH, CUMULATIVE_LENGTH, CUMULATIVE_TOTAL, LAST_TOTAL
  }

  private final int mDifference;
  private final int mStride;
  private final Statistic mStatistic;
  private long mN = 1;
  private long mLength;

  /**
   * Choose the progression and output statistic.
   * @param difference consecutive difference of the parts
   * @param odd restrict to odd lengths when true
   * @param statistic output statistic
   */
  protected ProgressionPartitionStatistics(final int difference, final boolean odd, final Statistic statistic) {
    mDifference = difference;
    mStride = odd ? 2 : 1;
    mStatistic = statistic;
    mLength = 1 - mStride;
  }

  @Override
  public Z next() {
    mLength += mStride;
    long firstTotal = mLength + mDifference * mLength * (mLength - 1) / 2;
    if (firstTotal > mN) {
      ++mN;
      mLength = 1;
      firstTotal = 1;
    }
    // The total increases by the length whenever the first part increases by one.
    final long count = 1 + (mN - firstTotal) / mLength;
    final long lastTotal = firstTotal + (count - 1) * mLength;
    switch (mStatistic) {
      case CUMULATIVE_LENGTH:
        return Z.valueOf(mLength).multiply(count);
      case CUMULATIVE_TOTAL:
        return Z.valueOf(firstTotal).add(lastTotal).multiply(count).divide2();
      case LAST_TOTAL:
        return Z.valueOf(lastTotal);
      default:
        return mN == lastTotal ? Z.valueOf(mLength) : Z.ZERO;
    }
  }
}
