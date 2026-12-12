package irvine.math.lattice;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts of acute or obtuse triangles in successively larger square grids.
 * @author Gregory Morse
 */
public final class GridTriangleAngles {

  // This limits the working array, not the term range. Larger squares use
  // the exact rectangular box counter instead of a dense product tree.
  private static final int MAX_DENSE_SPAN = 12000;

  private final boolean mAcute;
  private final int mDenseLimit;
  private final SquareSpanSum mSum = new SquareSpanSum();
  private Z[] mValues = {Z.ZERO};

  /**
   * Construct a square-grid triangle counter.
   * @param acute count acute rather than obtuse triangles
   */
  public GridTriangleAngles(final boolean acute) {
    this(acute, MAX_DENSE_SPAN);
  }

  GridTriangleAngles(final boolean acute, final int denseLimit) {
    mAcute = acute;
    mDenseLimit = denseLimit;
  }

  private static final class ProductTree {
    private final int[] mCounts;
    private final long[] mMoments;
    private long mTotalCount;
    private long mTotalMoment;
    private long mCount;
    private long mMoment;

    private ProductTree(final int bound) {
      mCounts = new int[bound + 1];
      mMoments = new long[bound + 1];
    }

    private void clear() {
      Arrays.fill(mCounts, 0);
      Arrays.fill(mMoments, 0);
      mTotalCount = 0;
      mTotalMoment = 0;
    }

    private void add(final int key, final int weight, final int span) {
      final long moment = (long) weight * span;
      mTotalCount += weight;
      mTotalMoment += moment;
      // At the dense limit the total weight is below 2 times the number
      // of triangular pairs, and therefore fits in each int tree entry.
      for (int j = key; j < mCounts.length; j += j & -j) {
        mCounts[j] += weight;
        mMoments[j] += moment;
      }
    }

    private void prefix(final int key) {
      mCount = 0;
      mMoment = 0;
      for (int j = key; j > 0; j -= j & -j) {
        mCount += mCounts[j];
        mMoment += mMoments[j];
      }
    }
  }

  // A corner-based count reduces one angle test to comparing r*u with
  // y*(s-y), for u=1..r and y=1..s-1. The symmetric angle test contributes
  // the same amount after summing over both box orientations in a square.
  // In each maximal-span shell, treat r=m,s<=m and s=m,r<m separately.
  private void fromLongerWidth(final ProductTree tree, final int first, final int last, final long[] count, final long[] other) {
    for (int m = 1; m <= last; ++m) {
      for (int y = 1; y <= m / 2; ++y) {
        tree.add(y * (m - y), 2 * y == m ? 1 : 2, m);
      }
      if (m >= first) {
        long c = 0;
        long p = 0;
        for (int u = 1; u <= m / 4; ++u) {
          // All products from s<=m are at most m^2/4, so u<m:
          // only one corner can have been selected in this test.
          tree.prefix(m * u - (mAcute ? 1 : 0));
          c += tree.mTotalCount - tree.mCount;
          p += tree.mTotalMoment - tree.mMoment;
        }
        count[m] = 8 * c;
        other[m] = 8 * p;
      }
    }
  }

  private void fromLongerHeight(final ProductTree tree, final int first, final int last, final long[] count, final long[] other) {
    final int maxProduct = last * last / 4;
    for (int m = 1; m <= last; ++m) {
      if (m >= first) {
        long c = 0;
        long p = 0;
        for (int y = 1; y <= m / 2; ++y) {
          final int weight = 2 * y == m ? 1 : 2;
          tree.prefix(y * (m - y) - (mAcute ? 0 : 1));
          c += weight * tree.mCount;
          p += weight * tree.mMoment;
        }
        count[m] += 4 * c;
        other[m] += 4 * p;
      }
      // Insert this height only after the query, so the two sweeps
      // do not both count a square box. Two corners halve the weight.
      for (int u = 1, limit = Math.min(m, maxProduct / m); u <= limit; ++u) {
        tree.add(m * u, u == m ? 1 : 2, m);
      }
    }
  }

  private void dense(final int first, final int last) {
    final long[] count = new long[last + 1];
    final long[] other = new long[last + 1];
    final ProductTree tree = new ProductTree(last * last / 4);
    fromLongerWidth(tree, first, last, count, other);
    tree.clear();
    fromLongerHeight(tree, first, last, count, other);
    for (int m = first; m <= last; ++m) {
      long c = mAcute ? -count[m] : count[m];
      long p = mAcute ? -other[m] : other[m];
      for (int t = 1; t <= m; ++t) {
        final int orientations = t == m ? 1 : 2;
        // For an obtuse triangle add the opposite-corner pair case.
        // For an acute triangle start with all triangles less the
        // right and obtuse opposite-corner cases, then subtract wedges.
        final long base = mAcute ? 4L * m * t - 2L * (m + t)
          : 2L * ((m + 1L) * (t + 1) - Functions.GCD.i(m, t) - 3);
        c += orientations * base;
        p += orientations * base * t;
      }
      mValues[m] = mSum.add(m, Z.valueOf(c), Z.valueOf(p));
    }
  }

  private void direct(final int first, final int last) {
    for (int m = first; m <= last; ++m) {
      final int n = m + 1;
      Z c = Z.ZERO;
      Z p = Z.ZERO;
      for (int t = 1; t <= m; ++t) {
        final Z boxes = mAcute ? GridTriangleBoxes.acute(n, t + 1) : GridTriangleBoxes.obtuse(n, t + 1);
        final Z oriented = t == m ? boxes : boxes.multiply2();
        c = c.add(oriented);
        p = p.add(oriented.multiply(t));
      }
      mValues[m] = mSum.add(m, c, p);
    }
  }

  /**
   * Return the number of triangles of the selected type in a square.
   * @param n number of points on a side
   * @return the number of triangles
   */
  public Z count(final long n) {
    final int span = Math.toIntExact(n - 1);
    if (span >= mValues.length) {
      final int first = mValues.length;
      final long expanded = Math.max(4L, 3L * (first - 1) / 2);
      final int last = Math.max(span, (int) Math.min(mDenseLimit, expanded));
      mValues = Arrays.copyOf(mValues, Math.addExact(last, 1));
      if (first <= mDenseLimit) {
        dense(first, Math.min(last, mDenseLimit));
      }
      if (last > mDenseLimit) {
        direct(Math.max(first, mDenseLimit + 1), last);
      }
    }
    return mValues[span];
  }
}
