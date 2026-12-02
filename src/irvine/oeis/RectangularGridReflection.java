package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * Counts rectangular grid patterns up to horizontal and vertical reflection.
 * @author Gregory Morse
 */
public final class RectangularGridReflection {
  private RectangularGridReflection() { }

  private static int[] fixedCells(final int rows, final int cols) {
    return new int[] {Math.multiplyExact(rows, cols), (rows & 1) * cols, rows * (cols & 1), (rows & 1) * (cols & 1)};
  }

  /**
   * Count orbits of grid colorings.
   * @param rows number of rows
   * @param cols number of columns
   * @param colors number of colors
   * @return the number of orbits
   */
  public static Z colorings(final int rows, final int cols, final int colors) {
    final int[] fixed = fixedCells(rows, cols);
    final Z q = Z.valueOf(colors);
    Z total = Z.ZERO;
    for (final int singles : fixed) {
      total = total.add(q.pow((fixed[0] - singles) / 2 + singles));
    }
    return total.divide(4);
  }

  /** Triangle of color counts, read by rows. */
  public static class Colors extends Triangle {
    private final int mColors;

    /**
     * Construct the triangle.
     * @param colors number of colors
     */
    protected Colors(final int colors) {
      mColors = colors;
      hasRAM(true);
    }

    @Override
    protected Z compute(final int n, final int k) {
      return colorings(n, k, mColors);
    }
  }

}
