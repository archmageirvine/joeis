package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * Semistandard tableaux counted jointly by entry sum and number of cells.
 * @author Gregory Morse
 */
public class TableauxByEntrySum extends BaseTriangle {

  private Z[][] mCoefficients = {};

  /** Construct the triangle read by row. */
  protected TableauxByEntrySum() {
    super(1, 1, 1);
  }

  private static void addFactor(final Z[][] a, final int weight, final int cells) {
    for (int n = weight; n < a.length; ++n) {
      for (int k = cells; k < a[n].length; ++k) {
        if (k - cells < a[n - weight].length) {
          a[n][k] = a[n][k].add(a[n - weight][k - cells]);
        }
      }
    }
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n >= mCoefficients.length) {
      final int limit = Math.max(n, mCoefficients.length + 7);
      final Z[][] a = new Z[limit + 1][];
      for (int j = 0; j <= limit; ++j) {
        a[j] = new Z[j + 1];
        Arrays.fill(a[j], Z.ZERO);
      }
      a[0][0] = Z.ONE;
      // Sum of all Schur functions: one factor per letter and one per pair of distinct letters.
      for (int j = 1; j <= limit; ++j) {
        addFactor(a, j, 1);
        for (int p = 1; p < j - p; ++p) {
          addFactor(a, j, 2);
        }
      }
      mCoefficients = a;
    }
    return mCoefficients[n][k];
  }
}
