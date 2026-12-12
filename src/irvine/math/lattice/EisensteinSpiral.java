package irvine.math.lattice;

import irvine.math.function.Functions;

/**
 * Coordinates in the counterclockwise Eisenstein lattice spiral.
 * @author Gregory Morse
 */
public final class EisensteinSpiral {

  private EisensteinSpiral() { }

  /**
   * Coordinates of the point x+y*omega for the primitive cube root omega.
   */
  public static final class Point {

    private final long mX;
    private final long mY;

    private Point(final long x, final long y) {
      mX = x;
      mY = y;
    }

    /**
     * First coordinate.
     * @return coefficient of 1
     */
    public long x() {
      return mX;
    }

    /**
     * Second coordinate.
     * @return coefficient of omega
     */
    public long y() {
      return mY;
    }

    /**
     * Squared modulus of the point.
     * @return Eisenstein norm
     */
    public long norm() {
      return mX * mX - mX * mY + mY * mY;
    }
  }

  /**
   * Locate a cell using the six sides of its hexagonal shell.
   * @param n cell index, starting at the origin
   * @return point
   */
  public static Point point(final long n) {
    if (n == 0) {
      return new Point(0, 0);
    }
    long r = Functions.SQRT.l(n / 3);
    if (r * (r + 1) <= (n - 1) / 3) {
      ++r;
    }
    final long t = (n - 3 * r * (r - 1) + 5 * r) % (6 * r);
    final long k = t % r;
    switch ((int) (t / r)) {
      case 0:
        return new Point(r, k);
      case 1:
        return new Point(r - k, r);
      case 2:
        return new Point(-k, r - k);
      case 3:
        return new Point(-r, -k);
      case 4:
        return new Point(-r + k, -r);
      default:
        return new Point(k, -r + k);
    }
  }
}
