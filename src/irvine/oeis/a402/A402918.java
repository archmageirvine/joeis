package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402918 a(n) is the area enclosed by the spirolateral of order k with turn angle 90 degrees, where k is the n-th positive integer not divisible by 4.
 * @author Sean A. Irvine
 */
public class A402918 extends Sequence1 {

  private int mN = 0;

  private long area(final int k) {
    final int[] dx = {1, 0, -1, 0};
    final int[] dy = {0, 1, 0, -1};
    int x = 0;
    int y = 0;
    int minX = 0;
    int maxX = 0;
    int minY = 0;
    int maxY = 0;

    // Store the segments
    final int[] x1 = new int[4 * k];
    final int[] y1 = new int[4 * k];
    final int[] x2 = new int[4 * k];
    final int[] y2 = new int[4 * k];

    int h = 0;
    int count = 0;
    boolean closed = false;

    for (int step = 0; step < 4 * k; ++step) {
      final int length = (step % k) + 1;
      final int nx = x + length * dx[h];
      final int ny = y + length * dy[h];
      x1[count] = x;
      y1[count] = y;
      x2[count] = nx;
      y2[count] = ny;
      ++count;
      x = nx;
      y = ny;
      minX = Math.min(minX, x);
      maxX = Math.max(maxX, x);
      minY = Math.min(minY, y);
      maxY = Math.max(maxY, y);
      h = (h + 1) & 3;
      if (x == 0 && y == 0 && h == 0 && (step + 1) % k == 0) {
        closed = true;
        break;
      }
    }
    if (!closed) {
      return -1;
    }
    // Count unit squares with nonzero winding number
    long result = 0;
    for (int ix = minX; ix < maxX; ++ix) {
      for (int iy = minY; iy < maxY; ++iy) {
        final int px2 = 2 * ix + 1;
        final int py2 = 2 * iy + 1;
        int winding = 0;
        for (int j = 0; j < count; ++j) {
          if (x1[j] == x2[j] && 2 * x1[j] > px2) {
            final int ymin = Math.min(y1[j], y2[j]);
            final int ymax = Math.max(y1[j], y2[j]);
            if (2 * ymin < py2 && py2 < 2 * ymax) {
              winding += y2[j] > y1[j] ? 1 : -1;
            }
          }
        }
        if (winding != 0) {
          ++result;
        }
      }
    }
    return result;
  }

  @Override
  public Z next() {
    while (true) {
      if ((++mN & 3) != 0) {
        final long a = area(mN);
        if (a >= 0) {
          return Z.valueOf(a);
        }
      }
    }
  }
}
