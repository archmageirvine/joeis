package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Line counts for Farey diagrams with discrete bounds on the coefficients.
 * @author Gregory Morse
 */
public class FareyDiagramLines extends BaseTriangle {
  private final boolean mAntidiagonals;
  private final boolean mDecreasing;

  /**
   * Choose the array reading order and line statistic.
   * @param antidiagonals whether to read the square array by antidiagonals
   * @param decreasing whether to use the decreasing-line statistic
   */
  protected FareyDiagramLines(final boolean antidiagonals, final boolean decreasing) {
    mAntidiagonals = antidiagonals;
    mDecreasing = decreasing;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int m = mAntidiagonals ? n - k : n;
    Z total = Z.ZERO;
    for (int u = 1; u <= m; ++u) {
      for (int v = 1; v <= k; ++v) {
        final int d = Functions.GCD.i(u, v);
        final Z term = Functions.PHI.z(d).multiply((u + (long) v) / d);
        total = mDecreasing ? total.add(term) : total.add(term.subtract(d == 1 ? 1 : 0).multiply2());
      }
    }
    if (!mDecreasing) {
      total = total.add(2);
      for (int u = 1; u <= m; ++u) {
        total = total.add(Functions.PHI.z(u));
      }
      for (int v = 1; v <= k; ++v) {
        total = total.add(Functions.PHI.z(v));
      }
    }
    return total;
  }
}
