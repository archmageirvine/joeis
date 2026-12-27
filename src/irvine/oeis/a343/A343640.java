package irvine.oeis.a343;

/**
 * A343640 Coordinate triples (x(n), y(n), z(n); n &gt;= 0) of the 3D square spiral filling space with shells of increasing radius for the sup-norm, in turn filled by squares extending from one pole to the opposite one.
 * @author Gregory Morse
 */
public class A343640 extends A343630 {

  private void square(final long r, final long z) {
    if (r == 0) {
      add(0, 0, z);
      return;
    }
    long x = r;
    long y = 0;
    int dx = 0;
    int dy = 1;
    for (long i = 0; i < 8 * r; ++i) {
      add(x, y, z);
      x += dx;
      y += dy;
      if (Math.abs(x) == Math.abs(y)) {
        final int t = dx;
        dx = -dy;
        dy = t;
      }
    }
  }

  @Override
  protected void shell(final long n, final int direction) {
    for (long h = -n; h <= n; ++h) {
      if (h == -n) {
        for (long r = 0; r <= n; ++r) {
          square(r, direction * h);
        }
      } else if (h == n) {
        for (long r = n; r >= 0; --r) {
          square(r, direction * h);
        }
      } else {
        square(n, direction * h);
      }
    }
  }
}
