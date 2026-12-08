package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts arrays with nondecreasing consecutive window sums in both directions.
 * @author Gregory Morse
 */
public final class MonotoneWindowSumArrays {

  private MonotoneWindowSumArrays() {
  }

  private static Z box(final int rows, final int columns, final int range) {
    // MacMahon's product, telescoped to one binomial ratio per added level.
    Z count = Z.ONE;
    for (int k = 0; k < range; ++k) {
      count = count.multiply(Binomial.binomial((long) rows + columns + k, rows))
        .divide(Binomial.binomial((long) rows + k, rows));
    }
    return count;
  }

  /**
   * Count arrays with entries from 0 to range inclusive.
   * @param rows number of rows
   * @param columns number of columns
   * @param step number of entries in a window
   * @param range largest entry
   * @return the number of arrays
   */
  public static Z count(final int rows, final int columns, final int step, final int range) {
    // Adjacent window sums differ only at the two ends. Comparisons therefore
    // stay within separate rectangles indexed by row and column modulo step.
    final int[] r = {step - rows % step, rows % step};
    final int[] c = {step - columns % step, columns % step};
    Z count = Z.ONE;
    for (int i = 0; i < r.length; ++i) {
      for (int j = 0; j < c.length; ++j) {
        if (r[i] != 0 && c[j] != 0) {
          count = count.multiply(box(rows / step + i, columns / step + j, range).pow((long) r[i] * c[j]));
        }
      }
    }
    return count;
  }
}
