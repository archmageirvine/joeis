package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.List;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.util.Point;

/**
 * A403032 a(n) = area of the convex hull of the points (x,y) with 1 &lt;= x,y &lt;= n-1 and x*y == 1 (mod n).
 * @author Sean A. Irvine
 */
public class A403032 extends Sequence2 {

  private int mN = 1;

  private static long cross(final Point a, final Point b, final Point c) {
    return (long) (b.left() - a.left()) * (c.right() - a.right()) - (long) (b.right() - a.right()) * (c.left() - a.left());
  }

  @Override
  public Z next() {
    ++mN;
    if (mN == 2 || mN == 3 || mN == 4 || mN == 6 || mN == 8 || mN == 12 || mN == 24) {
      return Z.ZERO;
    }

    final List<Point> points = new ArrayList<>();
    for (int x = 1; x < mN; ++x) {
      if (Functions.GCD.i(x, mN) == 1) {
        points.add(new Point(x, (int) LongUtils.modInverse(x, mN)));
      }
    }

    // Construct lower hull.
    final List<Point> hull = new ArrayList<>();
    for (final Point p : points) {
      while (hull.size() >= 2
        && cross(hull.get(hull.size() - 2), hull.get(hull.size() - 1), p) <= 0) {
        hull.remove(hull.size() - 1);
      }
      hull.add(p);
    }

    // Construct upper hull.
    final int lowerSize = hull.size();
    for (int i = points.size() - 2; i >= 0; --i) {
      final Point p = points.get(i);
      while (hull.size() > lowerSize && cross(hull.get(hull.size() - 2), hull.get(hull.size() - 1), p) <= 0) {
        hull.remove(hull.size() - 1);
      }
      hull.add(p);
    }
    // Shoelace formula.
    Z area2 = Z.ZERO;
    for (int i = 0; i < hull.size() - 1; ++i) {
      final Point a = hull.get(i);
      final Point b = hull.get(i + 1);
      area2 = area2.add(Z.valueOf(a.left()).multiply(b.right()).subtract(Z.valueOf(a.right()).multiply(b.left())));
    }
    return area2.abs().divide(2);
  }
}
