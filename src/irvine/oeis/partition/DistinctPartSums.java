package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Counts subsets of positive parts by sum, optionally weighting them by cardinality.
 * @author Gregory Morse
 */
public final class DistinctPartSums {
  private final Sequence mSource;
  private final boolean mWeighted;
  private final List<Integer> mParts = new ArrayList<>();
  private Z[] mCounts = {Z.ONE};
  private Z[] mWeights = {Z.ZERO};
  private Z mNext;

  /**
   * Choose the parts and whether to sum the number of parts over all subsets.
   * @param source increasing positive part sizes
   * @param weighted whether to track total cardinalities as well as counts
   */
  public DistinctPartSums(final Sequence source, final boolean weighted) {
    mSource = source;
    mWeighted = weighted;
    mNext = source.next();
  }

  private void extend(final int n) {
    if (n < mCounts.length) {
      return;
    }
    final int limit = Math.max(n, Math.multiplyExact(mCounts.length, 2));
    while (mNext != null && mNext.compareTo(limit) <= 0) {
      mParts.add(mNext.intValueExact());
      mNext = mSource.next();
    }
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    if (mWeighted) {
      mWeights = new Z[limit + 1];
      Arrays.fill(mWeights, Z.ZERO);
    }
    for (final int part : mParts) {
      for (int j = limit; j >= part; --j) {
        if (mWeighted) {
          mWeights[j] = mWeights[j].add(mWeights[j - part]).add(mCounts[j - part]);
        }
        mCounts[j] = mCounts[j].add(mCounts[j - part]);
      }
    }
  }

  /**
   * Return the number of subsets with a prescribed sum.
   * @param n sum
   * @return count
   */
  public Z count(final int n) {
    extend(n);
    return mCounts[n];
  }

  /**
   * Return the sum of cardinalities over the subsets with a prescribed sum.
   * @param n sum
   * @return total cardinality
   */
  public Z totalParts(final int n) {
    if (!mWeighted) {
      throw new IllegalStateException();
    }
    extend(n);
    return mWeights[n];
  }
}
