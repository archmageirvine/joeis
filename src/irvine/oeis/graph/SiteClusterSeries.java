package irvine.oeis.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Mean size of the occupied cluster at a site of a periodic lattice.
 * @author Gregory Morse
 */
public class SiteClusterSeries extends Sequence0 {

  /** Coordinate models for the neighbor shells. */
  protected enum Grid { SQUARE, TRIANGULAR, CUBIC, HONEYCOMB, DIAMOND }

  private final Grid mGrid;
  private int mAnchor;
  private final IntPredicate mShell;
  private final List<long[]> mCounts = new ArrayList<>();
  private int[][] mSteps;
  private int[] mFrontier;
  private boolean[] mSeen;
  private int mOrigin;

  /**
   * Construct the series with neighbors at the specified squared distances.
   * @param grid coordinate model
   * @param shell accepted squared distances (at most two steps on each axis)
   */
  protected SiteClusterSeries(final Grid grid, final IntPredicate shell) {
    mGrid = grid;
    mShell = shell;
  }

  private void prepare(final int n) {
    int width = 4 * n + 1;
    final int depth = mGrid == Grid.CUBIC || mGrid == Grid.DIAMOND ? 2 : 0;
    final boolean triangular = mGrid == Grid.TRIANGULAR || mGrid == Grid.HONEYCOMB;
    if (mGrid == Grid.HONEYCOMB) {
      // The honeycomb omits sites with x-y = 0 mod 3 in the triangular
      // lattice. Choose a stride making the linear index encode x-y mod 3.
      width += 2 - width % 3;
    }
    mSteps = new int[mGrid == Grid.HONEYCOMB ? 3 : mGrid == Grid.DIAMOND ? 2 : 1][];
    for (int type = 0; type < mSteps.length; ++type) {
      final List<Integer> steps = new ArrayList<>();
      for (int x = -2; x <= 2; ++x) {
        for (int y = -2; y <= 2; ++y) {
          for (int z = -depth; z <= depth; ++z) {
            if (mShell.test(x * x + y * y + z * z + (triangular ? x * y : 0))
              && (mGrid != Grid.HONEYCOMB || (type + x - y) % 3 != 0)
              && (mGrid != Grid.DIAMOND || x * y * z == 1 - 2 * type)) {
              steps.add(x + width * (y + width * z));
            }
          }
        }
      }
      mSteps[type] = steps.stream().mapToInt(Integer::intValue).toArray();
    }
    mSeen = new boolean[width * width * (depth == 0 ? 1 : width)];
    mOrigin = mSeen.length / 2;
    mFrontier = new int[n * mSteps[mSteps.length - 1].length + 1];
    mSeen[mOrigin] = true;
    mFrontier[0] = mOrigin;
  }

  // Redelmeier enumeration. The frontier includes all discovered sites,
  // even those forbidden by our choice of the origin as the least site.
  private void search(final int from, final int end, final int left, final long[] counts) {
    for (int i = from; i < end; ++i) {
      final int p = mFrontier[i];
      if (p >= mOrigin) {
        final int[] steps = mSteps[(p - mOrigin + mAnchor) % mSteps.length];
        if (left == 1) {
          // On the last step only the perimeter is needed.
          int t = end - mCounts.size();
          for (final int delta : steps) {
            if (!mSeen[p + delta]) {
              ++t;
            }
          }
          counts[t] = Math.incrementExact(counts[t]);
        } else {
          int next = end;
          for (final int delta : steps) {
            final int q = p + delta;
            if (!mSeen[q]) {
              mSeen[q] = true;
              mFrontier[next++] = q;
            }
          }
          search(i + 1, next, left - 1, counts);
          while (next > end) {
            mSeen[mFrontier[--next]] = false;
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mCounts.isEmpty()) {
      mCounts.add(null);
      return Z.ONE;
    }
    final int n = mCounts.size();
    prepare(n);
    final long[] counts = new long[mFrontier.length];
    final int start = mGrid == Grid.HONEYCOMB ? 1 : 0;
    for (mAnchor = start; mAnchor < mSteps.length; ++mAnchor) {
      search(0, 1, n, counts);
    }
    mCounts.add(counts);
    // Each fixed s-site animal with perimeter t contributes
    // s^2 p^(s-1)(1-p)^t. The corresponding probability series
    // with factor s instead of s^2 is identically 1; subtract (n+1)
    // times this identity to eliminate the largest animals.
    Z sum = Z.ZERO;
    for (int s = 1; s <= n; ++s) {
      final long[] row = mCounts.get(s);
      final int k = n + 1 - s;
      for (int t = k; t < row.length; ++t) {
        if (row[t] != 0) {
          sum = sum.signedAdd((k & 1) != 0, Binomial.binomial(t, k).multiply(row[t]).multiply(s).multiply(k));
        }
      }
    }
    return sum.divide(mSteps.length - start);
  }
}
