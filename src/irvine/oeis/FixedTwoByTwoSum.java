package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts nonnegative integer rectangles with a fixed sum in every 2 by 2 block.
 * @author Gregory Morse
 */
public final class FixedTwoByTwoSum {

  private FixedTwoByTwoSum() {
  }

  private static Z[] powers(final int sum, final int exponent) {
    final Z[] a = new Z[sum + 2];
    for (int k = 0; k < a.length; ++k) {
      a[k] = Z.valueOf(k).pow(exponent);
    }
    return a;
  }

  private static Z span(final Z[] powers, final int width) {
    return width == 0 ? Z.ONE : powers[width + 1].subtract(powers[width].multiply2()).add(powers[width - 1]);
  }

  /**
   * Count rectangles with at least two rows and columns.
   * @param rows number of rows
   * @param cols number of columns
   * @param sum the required block sum
   * @return the number of rectangles
   */
  public static Z count(final int rows, final int cols, final int sum) {
    if (rows < 2 || cols < 2 || sum < 0) {
      throw new IllegalArgumentException();
    }
    final Z[] rowsEven = powers(sum, rows / 2 + rows % 2);
    final Z[] rowsOdd = powers(sum, rows / 2);
    final Z[] colsEven = powers(sum, cols / 2 + cols % 2);
    final Z[] colsOdd = powers(sum, cols / 2);
    Z total = Z.ZERO;
    // Fix the vertical adjacent pair sums in the even columns.
    // Their canonical column has minimum 0 in the even rows.
    // Other columns differ from their canonical representative by
    // an alternating shift. The shift ranges are determined by extrema.
    for (int evenMax = 0; evenMax <= sum; ++evenMax) {
      final Z even = span(rowsEven, evenMax);
      for (int oddMax = 0; oddMax + evenMax <= sum; ++oddMax) {
        Z odd = Z.ZERO;
        for (int oddMin = 0; oddMin <= oddMax; ++oddMin) {
          odd = odd.add(span(rowsOdd, oddMax - oddMin).multiply(colsEven[oddMin + 1]));
        }
        total = total.add(even.multiply(odd).multiply(colsOdd[sum - evenMax - oddMax + 1]));
      }
    }
    return total;
  }

  /**
   * Count bounded rectangles whose absolute block diagonal difference exceeds the value bound.
   * @param rows number of rows
   * @param cols number of columns
   * @param bound maximum entry
   * @param stress required absolute difference
   * @return the number of rectangles
   */
  public static Z highStress(final int rows, final int cols, final int bound, final int stress) {
    if (stress <= bound) {
      throw new IllegalArgumentException();
    }
    if (stress - bound > bound) {
      return Z.ZERO;
    }
    // Complement one checkerboard color. Block sums become 2*bound +/- stress.
    // Adjacent blocks share two entries, so their sums cannot differ by 2*stress.
    // All sums are therefore equal; full complementation interchanges the choices.
    return count(rows, cols, bound - (stress - bound)).multiply2();
  }
}
