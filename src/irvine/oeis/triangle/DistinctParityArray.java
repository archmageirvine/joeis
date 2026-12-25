package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Read the rows of a refined distinct-partition count.
 * @author Gregory Morse
 */
public class DistinctParityArray extends AbstractSequence {

  /** Statistic of the selected parity in the partition. */
  protected enum Statistic {
    /** Number of odd parts. */
    ODD_COUNT,
    /** Number of even parts. */
    EVEN_COUNT,
    /** Sum of the odd parts. */
    ODD_SUM,
    /** Sum of the even parts. */
    EVEN_SUM,
    /** Number of distinct sizes in an unrestricted odd partition. */
    ODD_SIZES,
    /** Difference of the numbers of odd and even parts. */
    DIFFERENCE
  }

  private final Statistic mStatistic;
  private final DistinctParityCounts mCounts = new DistinctParityCounts();
  private int mN = -1;
  private int mK = 1;
  private int mLast = 0;
  private Z[] mMarked;

  /**
   * Construct the array.
   * @param statistic row refinement
   */
  protected DistinctParityArray(final Statistic statistic) {
    super(statistic == Statistic.ODD_SIZES ? 1 : 0);
    mStatistic = statistic;
    mN = getOffset() - 1;
  }

  private void advance() {
    ++mN;
    mK = 0;
    switch (mStatistic) {
      case ODD_COUNT:
        mLast = Functions.SQRT.i(mN);
        break;
      case EVEN_COUNT:
        mLast = (int) ((Functions.SQRT.l(4L * mN + 1) - 1) / 2);
        break;
      case ODD_SUM:
        mLast = mN;
        break;
      case EVEN_SUM:
        mLast = mN & ~1;
        break;
      case ODD_SIZES:
        mK = 1;
        mLast = Functions.SQRT.i(mN);
        mMarked = new Z[mLast + 1];
        for (int j = 1; j <= mLast; ++j) {
          mMarked[j] = mCounts.markedOddSizes(mN, j);
        }
        break;
      case DIFFERENCE:
        mK = -(int) ((Functions.SQRT.l(4L * mN + 1) - 1) / 2);
        mLast = Functions.SQRT.i(mN);
        while (mCounts.difference(mN, mK).isZero()) {
          ++mK;
        }
        while (mCounts.difference(mN, mLast).isZero()) {
          --mLast;
        }
        break;
      default:
        throw new IllegalStateException();
    }
  }

  @Override
  public Z next() {
    if (mK > mLast) {
      advance();
    }
    final int k = mK++;
    switch (mStatistic) {
      case ODD_COUNT:
      case EVEN_COUNT:
        return mCounts.count(mN, k, mStatistic == Statistic.EVEN_COUNT);
      case ODD_SUM:
      case EVEN_SUM:
        return mCounts.weight(mN, k, mStatistic == Statistic.EVEN_SUM);
      case DIFFERENCE:
        return mCounts.difference(mN, k);
      case ODD_SIZES:
        Z total = Z.ZERO;
        // Change the marking variable from t to t-1.
        for (int j = k; j <= mLast; ++j) {
          total = total.signedAdd(((j - k) & 1) == 0, mMarked[j].multiply(Binomial.binomial(j, k)));
        }
        return total;
      default:
        throw new IllegalStateException();
    }
  }
}
