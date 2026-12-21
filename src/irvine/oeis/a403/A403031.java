package irvine.oeis.a403;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A403031 a(n) = number of vertices of the convex hull of the points (x,y) with 1 &lt;= x,y &lt;= n-1 and x*y == 1 (mod n).
 * @author Sean A. Irvine
 */
public class A403031 extends Sequence2 {

  private static final long[] EXCEPTIONAL = {3, 4, 6, 8, 12, 24};
  private int mN = 1;

  // Cross product of three points.
  private static long cross(final long[] x, final long[] y, final int a, final int b, final int c) {
    return (x[b] - x[a]) * (y[c] - y[a]) - (y[b] - y[a]) * (x[c] - x[a]);
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    if (mN == 2) {
      return Z.ONE;
    }
    for (final long e : EXCEPTIONAL) {
      if (mN == e) {
        return Z.TWO;
      }
    }
    // Collect the points in increasing x-coordinate order.
    final long[] x = new long[mN];
    final long[] y = new long[mN];
    int size = 0;
    for (int k = 1; k < mN; ++k) {
      if (Functions.GCD.i(k, mN) == 1) {
        x[size] = k;
        y[size] = LongUtils.modInverse(k, mN);
        ++size;
      }
    }
    if (size <= 2) {
      return Z.valueOf(size);
    }
    // Construct lower hull.
    final int[] hull = new int[2 * size];
    int h = 0;
    for (int k = 0; k < size; ++k) {
      while (h >= 2 && cross(x, y, hull[h - 2], hull[h - 1], k) <= 0) {
        --h;
      }
      hull[h++] = k;
    }
    // Construct upper hull.
    final int lower = h;
    for (int k = size - 2; k >= 0; --k) {
      while (h > lower && cross(x, y, hull[h - 2], hull[h - 1], k) <= 0) {
        --h;
      }
      hull[h++] = k;
    }
    // The first vertex is repeated at the end.
    return Z.valueOf(h - 1);
  }
}
