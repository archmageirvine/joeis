package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts nonnegative coefficient assignments by the sum of the parts and the weighted sum.
 * @author Gregory Morse
 */
public final class LinearCombinationCounts {

  /** Order and repetition conditions on the parts. */
  public enum Parts {
    /** Unordered parts, with repetitions. */
    PARTITION,
    /** Unordered and distinct parts. */
    DISTINCT,
    /** Ordered parts, with repetitions. */
    COMPOSITION
  }

  private final Parts mParts;
  private Z[][] mCounts = {{Z.ONE}};

  private static final class Builder {
    private final Z[][] mTable;
    private final Parts mParts;
    private final int mSize;
    private int mPart;
    private int mRow;
    private long mRemaining;

    private Builder(final Parts parts, final int sum, final int weight) {
      mParts = parts;
      mSize = sum;
      mTable = new Z[sum + 1][weight + 1];
      for (final Z[] row : mTable) {
        Arrays.fill(row, Z.ZERO);
      }
      mTable[0][0] = Z.ONE;
      mPart = 1;
      mRow = parts == Parts.DISTINCT ? sum : 1;
      mRemaining = sum * (sum + 1L) / 2;
    }

    private void advance(final long work) {
      final long stop = mRemaining - Math.min(work, mRemaining);
      while (mRemaining > stop) {
        append(mTable[mRow - mPart], mTable[mRow], mPart);
        --mRemaining;
        if (mParts == Parts.COMPOSITION) {
          if (++mPart > mRow) {
            ++mRow;
            mPart = 1;
          }
        } else if (mParts == Parts.DISTINCT) {
          if (--mRow < mPart) {
            ++mPart;
            mRow = mSize;
          }
        } else if (++mRow > mSize) {
          mRow = ++mPart;
        }
      }
    }
  }

  /**
   * Sequential diagonal statistics, extending the exact cache incrementally.
   * @author Gregory Morse
   */
  public static class Diagonal extends Sequence0 {
    private final Parts mParts;
    private final boolean mCumulative;
    private Z[][] mTable = {{Z.ONE}};
    private Builder mBuilding;
    private long mWorkPerTerm;
    private int mN = -1;

    /**
     * Select a diagonal statistic of the coefficient table.
     * @param parts part structure to count
     * @param cumulative count all part sums at most n, rather than only sum n
     */
    protected Diagonal(final Parts parts, final boolean cumulative) {
      mParts = parts;
      mCumulative = cumulative;
    }

    @Override
    public Z next() {
      int capacity = mTable.length - 1;
      if (++mN > capacity) {
        mBuilding.advance(mBuilding.mRemaining);
        mTable = mBuilding.mTable;
        mBuilding = null;
        capacity = mTable.length - 1;
      }
      final int lead = capacity / 8 + 4;
      if (mBuilding == null && mN >= capacity - lead) {
        final int next = capacity + capacity / 4 + 8;
        mBuilding = new Builder(mParts, next, next);
        final int calls = capacity - mN + 1;
        mWorkPerTerm = (mBuilding.mRemaining + calls - 1) / calls;
      }
      if (mBuilding != null) {
        mBuilding.advance(mWorkPerTerm);
      }
      if (!mCumulative) {
        return mTable[mN][mN];
      }
      Z total = Z.ZERO;
      for (int k = 0; k <= mN; ++k) {
        total = total.add(mTable[k][mN]);
      }
      return total;
    }
  }

  /**
   * Choose the allowed part structures.
   * @param parts part structure to count
   */
  public LinearCombinationCounts(final Parts parts) {
    mParts = parts;
  }

  private static int grow(final int limit, final int required) {
    return required <= limit ? limit : Math.max(required, limit + limit / 3 + 8);
  }

  private void update(final int sum, final int weight) {
    final int oldSum = mCounts.length - 1;
    final int oldWeight = mCounts[0].length - 1;
    if (sum <= oldSum && weight <= oldWeight) {
      return;
    }
    final int s = grow(oldSum, sum);
    final int w = grow(oldWeight, weight);
    final Builder builder = new Builder(mParts, s, w);
    builder.advance(builder.mRemaining);
    mCounts = builder.mTable;
  }

  // The new part k contributes k to the sum and 0, k, 2k, ... to the weight.
  private static void append(final Z[] source, final Z[] target, final int k) {
    for (int r = 0; r < k && r < target.length; ++r) {
      Z total = Z.ZERO;
      for (int w = r; w < target.length; w += k) {
        total = total.add(source[w]);
        target[w] = target[w].add(total);
      }
    }
  }

  /**
   * Count assignments on structures with the specified part sum.
   * @param sum total of the unweighted parts
   * @param weight specified weighted sum
   * @return count
   */
  public Z get(final long sum, final long weight) {
    if (sum < 0 || weight < 0) {
      return Z.ZERO;
    }
    final int n = Math.toIntExact(sum);
    final int k = Math.toIntExact(weight);
    update(n, k);
    return mCounts[n][k];
  }

  /**
   * Count assignments on structures with the specified part sum and a bounded weighted sum.
   * @param sum total of the unweighted parts
   * @param weight upper bound on the weighted sum
   * @return count
   */
  public Z cumulative(final long sum, final long weight) {
    if (sum < 0 || weight < 0) {
      return Z.ZERO;
    }
    final int n = Math.toIntExact(sum);
    final int k = Math.toIntExact(weight);
    update(n, k);
    Z total = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      total = total.add(mCounts[n][j]);
    }
    return total;
  }
}
