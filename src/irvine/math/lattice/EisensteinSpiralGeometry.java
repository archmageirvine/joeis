package irvine.math.lattice;

import irvine.math.lattice.EisensteinSpiral.Point;

/**
 * Index and neighbor operations for the Eisenstein spiral.
 * @author Gregory Morse
 */
public final class EisensteinSpiralGeometry {

  private static final int[] DX = {1, 1, 0, -1, -1, 0};
  private static final int[] DY = {0, 1, 1, 0, -1, -1};

  private EisensteinSpiralGeometry() {
  }

  /**
   * Find the index of a lattice point.
   * @param x coefficient of 1
   * @param y coefficient of omega
   * @return spiral index
   */
  public static long index(final long x, final long y) {
    final long r = Math.max(Math.max(Math.abs(x), Math.abs(y)), Math.abs(x - y));
    if (r == 0) {
      return 0;
    }
    final long t;
    if (x == r && y < r) {
      t = y;
    } else if (y > 0) {
      t = 2 * r - x;
    } else if (x == -r && y > -r) {
      t = 3 * r - y;
    } else {
      t = 5 * r + x;
    }
    return Math.addExact(Math.multiplyExact(3 * r, r - 1), 1 + (t + r - 1) % (6 * r));
  }

  /**
   * Find the indices of the six neighboring cells.
   * @param n spiral index
   * @return indices, starting east and turning counterclockwise
   */
  public static long[] neighbors(final long n) {
    final Point p = EisensteinSpiral.point(n);
    final long[] indices = new long[DX.length];
    for (int k = 0; k < indices.length; ++k) {
      indices[k] = index(p.x() + DX[k], p.y() + DY[k]);
    }
    return indices;
  }
}
