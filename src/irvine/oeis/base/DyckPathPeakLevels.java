package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * Dyck paths with a prescribed set of allowed peak counts at each positive level.
 * Peaks correspond to leaves at that depth in the associated plane tree.
 * @author Gregory Morse
 */
public class DyckPathPeakLevels {

  private final Triangle mPascal = new Triangle();
  private final int mMin;
  private final IntPredicate mAllowed;
  private final List<Boolean> mAccepted = new ArrayList<>();
  private final List<Z[]> mPaths = new ArrayList<>();
  private final List<Z[]> mWeights = new ArrayList<>();

  /**
   * Construct the counter.
   * @param min minimum allowed number of leaves per level
   * @param allowed test for the number of leaves
   */
  public DyckPathPeakLevels(final int min, final IntPredicate allowed) {
    mMin = min;
    mAllowed = allowed;
    mPaths.add(new Z[] {Z.ONE});
    mWeights.add(new Z[0]);
  }

  private Z weight(final int i, final int j) {
    final Z[] row = mWeights.get(i + j);
    if (row[i] == null) {
      // Choose the leaves among i vertices, then distribute j children
      // among the remaining vertices in nonempty ordered groups.
      Z sum = Z.ZERO;
      for (int k = Math.max(mMin, i - j); k < i; ++k) {
        if (mAccepted.get(k)) {
          sum = sum.add(mPascal.get(i, k).multiply(mPascal.get(j - 1, i - k - 1)));
        }
      }
      row[i] = sum;
    }
    return row[i];
  }

  private void advance() {
    final int n = mPaths.size();
    final Z[] row = new Z[n + 1];
    // Retain Pascal rows through n-1 for the repeated level transitions.
    for (int k = 0; k < n; ++k) {
      mPascal.next();
    }
    mWeights.add(new Z[n]);
    mAccepted.add(mAllowed.test(n - 1));
    // row[j] counts trees with n edges and j vertices at maximum depth.
    row[n] = Z.ONE;
    for (int j = Math.max(1, mMin); j < n; ++j) {
      final Z[] prev = mPaths.get(n - j);
      Z sum = Z.ZERO;
      for (int i = mMin + 1; i < prev.length; ++i) {
        if (!prev[i].isZero()) {
          sum = sum.add(prev[i].multiply(weight(i, j)));
        }
      }
      row[j] = sum;
    }
    mPaths.add(row);
  }

  /**
   * Count the paths.
   * @param n semilength
   * @return number of paths
   */
  public Z count(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    while (mPaths.size() <= n) {
      advance();
    }
    final Z[] row = mPaths.get(Math.toIntExact(n));
    Z sum = Z.ZERO;
    for (int j = Math.max(1, mMin); j <= n; ++j) {
      if (mAllowed.test(j)) {
        sum = sum.add(row[j]);
      }
    }
    return sum;
  }
}
