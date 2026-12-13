package irvine.math.lattice;

/**
 * Shell-equivalent graph for the centered Goldberg quadrilateral tiling.
 * @author Gregory Morse
 */
public class GoldbergSectorLattice extends CubicLattice {

  // Interior coordinates satisfy x > 0 and 0 <= y < x.
  // The six inner connections join the center to the odd sectors' tips.
  private static final int SECTORS = 12;

  @Override
  public int neighbourCount(final long point) {
    final long x = ordinate(point, 0);
    final long y = ordinate(point, 1);
    if (x == 0) {
      return y == 0 ? 6 : 2;
    }
    final long sector = ordinate(point, 2);
    int degree = 1 + (y < x - 1 ? 2 : 0) + (y > 0 ? 1 : 0);
    if (y == 0) {
      degree += x == 1 ? 3 + (int) (sector & 1) : (x & 1) != 0 ? 2 : 0;
    }
    if (x > 1 && y == x - 1) {
      degree += 2;
    }
    return degree;
  }

  @Override
  public long neighbour(final long point, final int neighbourNumber) {
    final long x = ordinate(point, 0);
    final long y = ordinate(point, 1);
    final long t = ordinate(point, 2);
    if (x == 0) {
      return y == 0 ? toPoint(0, 1, 2L * neighbourNumber + 1)
        : neighbourNumber == 0 ? origin() : toPoint(1, 0, t);
    }
    int k = neighbourNumber;
    if (k-- == 0) {
      return point + 1;
    }
    if (y < x - 1) {
      if (k-- == 0) {
        return point - 1;
      }
      if (k-- == 0) {
        return point + Y1;
      }
    }
    if (y > 0 && k-- == 0) {
      return point - Y1;
    }
    final long before = (t + SECTORS - 1) % SECTORS;
    final long after = (t + 1) % SECTORS;
    if (y == 0) {
      if (x == 1) {
        switch (k) {
          case 0:
            return toPoint(1, 0, before);
          case 1:
            return toPoint(1, 0, after);
          case 2:
            return toPoint(3, 0, after);
          default:
            return toPoint(0, 1, t);
        }
      }
      if ((x & 1) != 0) {
        return k == 0 ? toPoint(x / 2, x / 2 - 1, before) : toPoint(x / 2 + 1, x / 2, before);
      }
    }
    return toPoint(2 * x + 2 * k - 1, 0, after);
  }

  @Override
  public long distanceBound(final long point) {
    // Radial coordinates may double across a sector seam.
    return 0;
  }
}
