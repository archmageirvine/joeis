package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Histograms of runs-resistance for integer compositions or partitions.
 * @author Gregory Morse
 */
public final class CompositionResistanceCounts {

  private final BinaryWordResistance mResistance = new BinaryWordResistance();
  private final boolean mPartitions;
  private final boolean mAnalyzeCuts;
  private int mN = -1;
  private int[] mParts;
  private Z[] mRuns;
  private Z[] mCuts;
  private Z mEqual;
  private Z mLess;

  /**
   * Construct the counter.
   * @param partitions restrict to weakly decreasing parts
   */
  public CompositionResistanceCounts(final boolean partitions) {
    this(partitions, false);
  }

  /**
   * Construct the counter.
   * @param partitions restrict to weakly decreasing parts
   * @param cuts also analyze cuts-resistance
   */
  public CompositionResistanceCounts(final boolean partitions, final boolean cuts) {
    mPartitions = partitions;
    mAnalyzeCuts = cuts;
  }

  private void visit(final int left, final int limit, final int depth) {
    if (left == 0) {
      final int runs = mResistance.compositionRuns(mParts, depth);
      mRuns[runs] = mRuns[runs].add(1);
      if (mAnalyzeCuts) {
        final int cuts = mResistance.compositionCuts(mParts, depth);
        mCuts[cuts] = mCuts[cuts].add(1);
        if (runs == cuts) {
          mEqual = mEqual.add(1);
        } else if (runs + 1 == cuts) {
          mLess = mLess.add(1);
        }
      }
    } else {
      for (int k = 1; k <= limit; ++k) {
        mParts[depth] = k;
        visit(left - k, mPartitions ? Math.min(k, left - k) : left - k, depth + 1);
      }
    }
  }

  private void compute(final int n) {
    if (mN != n) {
      mN = n;
      mParts = new int[n];
      mRuns = new Z[n + 1];
      Arrays.fill(mRuns, Z.ZERO);
      mCuts = new Z[n + 1];
      Arrays.fill(mCuts, Z.ZERO);
      mEqual = Z.ZERO;
      mLess = Z.ZERO;
      visit(n, n, 0);
    }
  }

  /**
   * Count the compositions or partitions of the specified resistance.
   * @param n weight
   * @param k runs-resistance
   * @return count
   */
  public Z runs(final int n, final int k) {
    compute(n);
    return k < 0 || k > n ? Z.ZERO : mRuns[k];
  }

  /**
   * Count by cuts-resistance.
   * @param n weight
   * @param k cuts-resistance
   * @return count
   */
  public Z cuts(final int n, final int k) {
    compute(n);
    return mCuts[k];
  }

  /**
   * Count the compositions or partitions with the specified relation between resistances.
   * @param n weight
   * @param equal true for equal; false for one less than the cuts-resistance
   * @return count
   */
  public Z compare(final int n, final boolean equal) {
    compute(n);
    return equal ? mEqual : mLess;
  }
}
