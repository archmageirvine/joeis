package irvine.oeis.a400;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A400020 Number of lattice points after n rounds, starting with (0,0), (1,0), (2,0), (0,1), (1,1), where each round adds the orthocenter of every triangle formed by points present at the start of that round whenever both coordinates of the orthocenter are integers.
 * @author Sean A. Irvine
 */
public class A400020 extends Sequence0 {

  // After Alper Ferudun

  private static final class Point {
    private final Z mX;
    private final Z mY;

    private Point(final Z x, final Z y) {
      mX = x;
      mY = y;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Point)) {
        return false;
      }
      final Point other = (Point) obj;
      return mX.equals(other.mX) && mY.equals(other.mY);
    }

    @Override
    public int hashCode() {
      return 31 * mX.hashCode() + mY.hashCode();
    }
  }

  private final Set<Point> mPoints = new HashSet<>();
  private boolean mFirst = true;

  /** Construct the sequence. */
  public A400020() {
    mPoints.add(new Point(Z.ZERO, Z.ZERO));
    mPoints.add(new Point(Z.ONE, Z.ZERO));
    mPoints.add(new Point(Z.TWO, Z.ZERO));
    mPoints.add(new Point(Z.ZERO, Z.ONE));
    mPoints.add(new Point(Z.ONE, Z.ONE));
  }

  private static boolean divisible(final Z a, final Z b) {
    return a.divide(b).multiply(b).equals(a);
  }

  private void expand() {
    final List<Point> points = new ArrayList<>(mPoints);
    final int size = points.size();
    final Set<Point> added = new HashSet<>();

    for (int i = 0; i < size; ++i) {
      final Point a = points.get(i);
      final Z x = a.mX;
      final Z y = a.mY;

      for (int j = i + 1; j < size; ++j) {
        final Point b = points.get(j);
        final Z u = b.mX.subtract(x);
        final Z v = b.mY.subtract(y);
        final Z r = u.multiply(u).add(v.multiply(v));
        for (int k = j + 1; k < size; ++k) {
          final Point c = points.get(k);
          final Z s = c.mX.subtract(x);
          final Z t = c.mY.subtract(y);
          final Z d = u.multiply(t).subtract(v.multiply(s));
          if (d.isZero()) {
            continue;
          }
          final Z z = s.multiply(s).add(t.multiply(t));
          final Z p = r.multiply(t).subtract(z.multiply(v));
          final Z q = u.multiply(z).subtract(s.multiply(r));
          if (divisible(p, d) && divisible(q, d)) {
            final Z px = x.add(u).add(s).subtract(p.divide(d));
            final Z py = y.add(v).add(t).subtract(q.divide(d));
            added.add(new Point(px, py));
          }
        }
      }
    }
    mPoints.addAll(added);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      expand();
    }
    return Z.valueOf(mPoints.size());
  }
}
