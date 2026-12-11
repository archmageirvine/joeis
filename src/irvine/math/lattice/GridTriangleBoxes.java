package irvine.math.lattice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.LongOrderedPair;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.util.Triple;

/**
 * Triangles with specified bounding rectangles and right triangles on the grid.
 * @author Gregory Morse
 */
public final class GridTriangleBoxes {

  private GridTriangleBoxes() {
  }

  /**
   * Count triangles whose exact bounding box is the given rectangle.
   * @param n number of rows
   * @param k number of columns
   * @return the number of triangles
   */
  public static Z triangles(final int n, final int k) {
    final long r = n - 1L;
    final long s = k - 1L;
    if (r <= 0 || s <= 0) {
      return Z.ZERO;
    }
    // Disjoint cases: an opposite corner pair; exactly one corner; two
    // adjacent corners. The counts are 2(nk-gcd(r,s)-1), 4(r-1)(s-1),
    // and 2(r+s-2), respectively.
    return Z.valueOf(r * s).multiply(6).subtract(2 * Functions.GCD.l(r, s));
  }

  private static long wedge(final int r, final int s, final boolean right) {
    long count = 0;
    for (int y = 1; y < s; ++y) {
      final long p = (long) y * (s - y);
      if (right) {
        final long q = p / r;
        if (q <= r && p % r == 0) {
          count += q == r ? 1 : 2;
        }
      } else {
        final long q = (p - 1) / r;
        count += 2 * Math.min(q, r) - (q >= r ? 1 : 0);
      }
    }
    return count;
  }

  private static Z nonacute(final int n, final int k, final boolean right) {
    final int r = n - 1;
    final int s = k - 1;
    if (r <= 0 || s <= 0) {
      return Z.ZERO;
    }
    // A triangle spanning the rectangle includes a corner. First count the
    // ones with an opposite corner pair: any interior noncollinear point
    // makes an obtuse triangle, and the two other corners make right ones.
    final long opposite = right ? 2 : (long) n * k - Functions.GCD.l(r, s) - 3;
    // Otherwise use corner (0,0) and the other points (r,y), (x,s).
    // The dot product at (r,y) is r(r-x)-y(s-y); the symmetric test is
    // at (x,s). Weight triangles with two corners by one half since either
    // corner can be chosen. Wedge counts are doubled to avoid fractions.
    return Z.valueOf(opposite).add(wedge(r, s, right)).add(wedge(s, r, right)).multiply2();
  }

  /**
   * Count obtuse triangles with a specified bounding rectangle.
   * @param n number of rows
   * @param k number of columns
   * @return the number of obtuse triangles
   */
  public static Z obtuse(final int n, final int k) {
    return nonacute(n, k, false);
  }

  /**
   * Count acute triangles with a specified bounding rectangle.
   * @param n number of rows
   * @param k number of columns
   * @return the number of acute triangles
   */
  public static Z acute(final int n, final int k) {
    return triangles(n, k).subtract(obtuse(n, k)).subtract(nonacute(n, k, true));
  }

  /**
   * Count right triangles with a vertex at the origin in the grid [0,n] squared.
   * @param n grid coordinate bound
   * @return the number of right triangles
   */
  public static Z rightAtOrThroughOrigin(final long n) {
    Z interior = Z.ZERO;
    for (long x = 1; x <= n; ++x) {
      for (long y = 1; y <= n; ++y) {
        final long g = Functions.GCD.l(x, y);
        interior = interior.add(Math.min(x / (y / g), (n - y) / (x / g)));
      }
    }
    // Right angles at the origin or on either axis contribute n^2 each.
    // Reflection exchanges the two perpendicular rays at interior points.
    return Z.valueOf(n).square().multiply(3).add(interior.multiply2());
  }

  /**
   * Count congruence classes of right triangles in an n by n grid of points.
   * @param n number of points on a side
   * @return the number of congruence classes
   */
  public static Z rightCongruences(final long n) {
    final int bound = Math.toIntExact(n - 1);
    final Set<LongOrderedPair> legs = new HashSet<>();
    for (int a = 1; a <= bound; ++a) {
      for (int b = 0; b <= a; ++b) {
        if (Functions.GCD.i(a, b) == 1) {
          final long norm = (long) a * a + (long) b * b;
          // Take the shorter and longer legs as h(a,b) and k(-b,a).
          // With h <= k and b <= a their box is no larger in either
          // maximum-span test than using the other perpendicular ray.
          for (int k = 1; k <= bound / a; ++k) {
            final int hmax = Math.min(k, (bound - k * b) / a);
            for (int h = 1; h <= hmax; ++h) {
              legs.add(new LongOrderedPair(norm * h * h, norm * k * k));
            }
          }
        }
      }
    }
    return Z.valueOf(legs.size());
  }

  /** Count congruence classes of triangles of a prescribed angle type. */
  public static final class Congruences {
    /** Select a triangle class. */
    public enum Kind {
      /** Acute triangles. */
      ACUTE,
      /** Obtuse triangles. */
      OBTUSE,
      /** Triangles with three different side lengths. */
      SCALENE
    }

    private final Kind mKind;
    private final Set<Triple<Long>> mShapes = new HashSet<>();
    private int mBound = 0;
    private Z[] mCounts = {Z.ZERO};

    /**
     * Construct a congruence counter.
     * @param kind desired triangle class
     */
    public Congruences(final Kind kind) {
      mKind = kind;
    }

    private boolean matches(final long[] lengths) {
      switch (mKind) {
        case ACUTE:
          return lengths[0] > lengths[2] - lengths[1];
        case OBTUSE:
          return lengths[0] < lengths[2] - lengths[1];
        default:
          return lengths[0] != lengths[1] && lengths[1] != lengths[2];
      }
    }

    private static long norm(final long x, final long y) {
      return x * x + y * y;
    }

    private void add(final int x1, final int y1, final int x2, final int y2) {
      if ((long) x1 * y2 == (long) x2 * y1) {
        return;
      }
      final long[] lengths = {norm(x1, y1), norm(x2, y2), norm(x1 - x2, y1 - y2)};
      Arrays.sort(lengths);
      if (matches(lengths)) {
        mShapes.add(new Triple<>(lengths[0], lengths[1], lengths[2]));
      }
    }

    /**
     * Count congruence classes in a square.
     * @param n number of points on a side
     * @return the number of congruence classes
     */
    public Z count(final long n) {
      final int bound = Math.toIntExact(n - 1);
      if (bound > mBound) {
        final int last = Math.toIntExact(Math.max(bound, 3L * mBound / 2));
        mCounts = Arrays.copyOf(mCounts, last + 1);
        for (int r = mBound + 1; r <= last; ++r) {
          for (int s = 1; s <= r; ++s) {
            // Up to reflection, the corner at (0,0) belongs to the triangle.
            for (int y = 0; y <= s; ++y) {
              for (int x = 0; x <= r; ++x) {
                add(r, s, x, y);
                if (y < s && x < r) {
                  add(r, y, x, s);
                }
              }
            }
          }
          mCounts[r] = Z.valueOf(mShapes.size());
        }
        mBound = last;
      }
      return mCounts[bound];
    }
  }
}
