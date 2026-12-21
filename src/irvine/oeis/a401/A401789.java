package irvine.oeis.a401;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401789 Triangles visited by a fers moving on a spirally numbered triangular grid always to the lowest available unvisited triangle.
 * @author Sean A. Irvine
 */
public class A401789 extends Sequence1 {

  private static final class Point {
    private final int mI;
    private final int mJ;
    private final int mK;

    private Point(final int i, final int j, final int k) {
      mI = i;
      mJ = j;
      mK = k;
    }

    @Override
    public int hashCode() {
      return (mI * 31 + mJ) * 31 + mK;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Point)) {
        return false;
      }
      final Point other = (Point) obj;
      return mI == other.mI && mJ == other.mJ && mK == other.mK;
    }
  }

  private final Set<Point> mVisited = new HashSet<>();
  private Point mCurrent = new Point(0, 0, 0);

  private static Z toN(final int i, final int j, final int k) {
    if (i == 0 && j == 0 && k == 0) {
      return Z.ONE;
    }
    final int m = Math.max(Math.max(Math.abs(i), Math.abs(j)), Math.abs(k));
    final int inner = 1 + 6 * m * (m - 1);
    if (k == -m && i < m) {
      return Z.valueOf(inner + m + j - i);
    } else if (j == m) {
      return Z.valueOf(inner + 3L * m + k - i);
    } else if (i == -m) {
      return Z.valueOf(inner + 5L * m + k - j);
    } else if (k == m) {
      return Z.valueOf(inner + 7L * m + i - j);
    } else if (j == -m) {
      return Z.valueOf(inner + 9L * m + i - k);
    }
    return Z.valueOf(inner + 11L * m + j - k);
  }

  private static Point[] moves(final Point p) {
    final int i = p.mI;
    final int j = p.mJ;
    final int k = p.mK;

    if (i + j + k == 0) {
      return new Point[] {
        new Point(i - 1, j - 1, k + 1),
        new Point(i - 1, j + 1, k - 1),
        new Point(i + 1, j - 1, k - 1)
      };
    }

    return new Point[] {
      new Point(i + 1, j + 1, k - 1),
      new Point(i + 1, j - 1, k + 1),
      new Point(i - 1, j + 1, k + 1)
    };
  }

  @Override
  public Z next() {
    if (mVisited.isEmpty()) {
      mVisited.add(mCurrent);
      return Z.ONE;
    }
    Point best = null;
    Z bestN = null;
    for (final Point p : moves(mCurrent)) {
      if (!mVisited.contains(p)) {
        final Z n = toN(p.mI, p.mJ, p.mK);
        if (bestN == null || n.compareTo(bestN) < 0) {
          bestN = n;
          best = p;
        }
      }
    }
    if (best == null) {
      return null;
    }
    mCurrent = best;
    mVisited.add(best);
    return bestN;
  }
}
