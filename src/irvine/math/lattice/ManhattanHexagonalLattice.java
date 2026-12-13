package irvine.math.lattice;

/**
 * The directed triangular lattice with alternating orientations on parallel lines.
 * The coordinate axes have angle 120 degrees, so the third direction is their sum.
 * @author Gregory Morse
 */
public class ManhattanHexagonalLattice extends SquareLattice {

  private static long sign(final long coordinate) {
    return 1 - 2 * (coordinate & 1);
  }

  @Override
  public int neighbourCount(final long point) {
    return 3;
  }

  @Override
  public long neighbour(final long point, final int neighbourNumber) {
    final long x = x(point);
    final long y = y(point);
    switch (neighbourNumber) {
      case 0:
        return point + sign(y);
      case 1:
        return point + Y1 * sign(x);
      default:
        return point + (1 + Y1) * sign(x + y);
    }
  }

  @Override
  public long distanceBound(final long point) {
    final long x = x(point);
    final long y = y(point);
    return Math.max(Math.abs(x - y), Math.max(Math.abs(x), Math.abs(y)));
  }

  @Override
  public long norm(final long point) {
    final long x = x(point);
    final long y = y(point);
    return x * x + y * y - x * y;
  }
}
