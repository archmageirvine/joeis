package irvine.math.lattice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.LongOrderedPair;
import irvine.math.z.Z;

/**
 * Counts of nondegenerate isosceles triangles in rectangular point grids.
 * @author Gregory Morse
 */
public final class GridIsoscelesTriangles {

  private GridIsoscelesTriangles() {
  }

  /** Select the angle at the apex. */
  public enum Angle {
    /** Any apex angle. */
    ANY,
    /** Acute apex angle. */
    ACUTE,
    /** Right apex angle. */
    RIGHT,
    /** Obtuse apex angle. */
    OBTUSE;

    private boolean accepts(final long h, final int k) {
      switch (this) {
        case ACUTE:
          return h > k;
        case RIGHT:
          return h == k;
        case OBTUSE:
          return h < k;
        default:
          return true;
      }
    }
  }

  @FunctionalInterface
  private interface Shape {
    void accept(int r, int s, int units, long ha, long hb, int ka, int kb);
  }

  private static int gcd(int a, int b) {
    while (b != 0) {
      final int r = a % b;
      a = b;
      b = r;
    }
    return a;
  }

  private static void shapes(final int previous, final int bound, final Angle angle, final Shape shape) {
    // With apex at the origin the sum and difference of the two leg vectors
    // are perpendicular. Write them as h(a,b) and k(-b,a), with a >= b >= 0
    // primitive, h,k positive, up to grid symmetries and exchange of the legs.
    // The full orientation orbit has size eight, or four on an axis/diagonal.
    for (int a = 1; a <= bound; ++a) {
      final int lastK = bound / a;
      if (lastK == 1 && (a & 1) == 0) {
        continue;
      }
      final int stepB = lastK == 1 ? 2 : 1;
      for (int b = lastK == 1 ? 1 : 0; b <= a; b += stepB) {
        if (gcd(a, b) != 1) {
          continue;
        }
        // The leg vectors are integral iff both scales are even, or both
        // primitive coordinates are odd and the scales have equal parity.
        final int stepK = ((a ^ b) & 1) == 0 ? 1 : 2;
        final int units = b == 0 || a == b ? 1 : 2;
        for (int k = stepK; k <= lastK; k += stepK) {
          final int ka = k * a;
          final int kb = k * b;
          // The larger of the two spans is max(ka, (ha+kb)/2).
          final long lo = ka > previous ? 1 : Math.max(1L, (2L * previous - kb) / a + 1);
          final long hi = (2L * bound - kb) / a;
          for (long h = lo + ((lo ^ k) & 1); h <= hi; h += 2) {
            if (angle.accepts(h, k)) {
              final long ha = h * a;
              final long hb = h * b;
              final int r = Math.max(kb, (int) ((ha + kb) / 2));
              final int s = Math.max(ka, (int) ((hb + ka) / 2));
              shape.accept(r, s, units, ha, hb, ka, kb);
            }
          }
        }
      }
    }
  }

  private static int grow(final int old, final int needed) {
    return Math.toIntExact(Math.max(needed, Math.max(4L, 3L * old / 2)));
  }

  // Use primitive counters in the inner loop, promoting a bucket if needed.
  private static final class Buckets {
    private final long[] mSmall;
    private final Map<Integer, Z> mBig = new HashMap<>();

    private Buckets(final int size) {
      mSmall = new long[size];
    }

    private void add(final int index, final long value) {
      final long old = mSmall[index];
      if (old >= 0 && value <= Long.MAX_VALUE - old) {
        mSmall[index] = old + value;
      } else if (old >= 0) {
        mSmall[index] = -1;
        mBig.put(index, Z.valueOf(old).add(value));
      } else {
        mBig.put(index, mBig.get(index).add(value));
      }
    }

    private Z get(final int index) {
      return mSmall[index] < 0 ? mBig.get(index) : Z.valueOf(mSmall[index]);
    }
  }

  /** Cache for counts in successively larger squares. */
  public static final class Squares {
    private final Angle mAngle;
    private Z[] mPlaced = {Z.ZERO};
    private Z[] mBoundary = {Z.ZERO};
    private Z mCount = Z.ZERO;
    private Z mSpan = Z.ZERO;
    private Z mProduct = Z.ZERO;

    /**
     * Construct a square-grid counter.
     * @param angle allowed apex angle
     */
    public Squares(final Angle angle) {
      mAngle = angle;
    }

    private void ensure(final int span) {
      if (span < mPlaced.length) {
        return;
      }
      final int first = mPlaced.length;
      final int last = grow(first - 1, span);
      final int size = last - first + 1;
      final Buckets count = new Buckets(size);
      final Buckets sum = new Buckets(size);
      final Buckets product = new Buckets(size);
      final Buckets boundary = new Buckets(size);
      shapes(first - 1, last, mAngle, (r, s, units, ha, hb, ka, kb) -> {
        final int i = Math.max(r, s) - first;
        count.add(i, units);
        sum.add(i, units * ((long) r + s));
        product.add(i, (long) units * r * s);
        boundary.add(i, (r == s ? 4 : 2) * units);
      });
      mPlaced = Arrays.copyOf(mPlaced, last + 1);
      mBoundary = Arrays.copyOf(mBoundary, last + 1);
      for (int i = first; i <= last; ++i) {
        mCount = mCount.add(count.get(i - first));
        mSpan = mSpan.add(sum.get(i - first));
        mProduct = mProduct.add(product.get(i - first));
        final long n = i + 1L;
        // Each bounding box of spans r,s has (n-r)(n-s) placements.
        mPlaced[i] = mCount.multiply(n).subtract(mSpan).multiply(n).add(mProduct).shiftLeft(2);
        mBoundary[i] = boundary.get(i - first);
      }
    }

    /**
     * Return the number of placements in a square.
     * @param n number of points on each side
     * @return the number of triangles
     */
    public Z count(final long n) {
      final int span = Math.toIntExact(n - 1);
      ensure(span);
      return mPlaced[span];
    }

    /**
     * Return the sum of bounding box counts with dimensions n by k, k at most n.
     * @param n number of points on the longer side
     * @return the sum of bounding box counts
     */
    public Z boundingRowSum(final long n) {
      final int span = Math.toIntExact(n - 1);
      ensure(span);
      return mBoundary[span];
    }
  }

  /** Cache for rectangular grids or exact bounding boxes. */
  public static final class Rectangles {
    private final Angle mAngle;
    private final boolean mBoundingBoxes;
    private Z[][] mCounts = {{Z.ZERO}};

    /**
     * Construct a rectangular-grid counter.
     * @param angle allowed apex angle
     * @param boundingBoxes count only exact bounding boxes if true
     */
    public Rectangles(final Angle angle, final boolean boundingBoxes) {
      mAngle = angle;
      mBoundingBoxes = boundingBoxes;
    }

    /**
     * Return the number of triangles for the given pair of dimensions.
     * @param n number of points on one side
     * @param k number of points on the other side
     * @return the number of triangles
     */
    public Z count(final int n, final int k) {
      final int needed = Math.max(n, k) - 1;
      if (needed >= mCounts.length) {
        final int bound = grow(mCounts.length - 1, needed);
        final Z[][] counts = new Z[bound + 1][bound + 1];
        for (final Z[] row : counts) {
          Arrays.fill(row, Z.ZERO);
        }
        shapes(0, bound, mAngle, (r, s, units, ha, hb, ka, kb) -> {
          counts[r][s] = counts[r][s].add(2L * units);
          counts[s][r] = counts[s][r].add(2L * units);
        });
        if (!mBoundingBoxes) {
          // Sum each coordinate twice to account for the translations.
          for (int pass = 0; pass < 2; ++pass) {
            for (int r = 1; r <= bound; ++r) {
              for (int s = 1; s <= bound; ++s) {
                counts[r][s] = counts[r][s].add(counts[r - 1][s]);
              }
            }
            for (int r = 1; r <= bound; ++r) {
              for (int s = 1; s <= bound; ++s) {
                counts[r][s] = counts[r][s].add(counts[r][s - 1]);
              }
            }
          }
        }
        mCounts = counts;
      }
      return mCounts[n - 1][k - 1];
    }
  }

  /**
   * Return the number of isosceles triangles up to congruence in a square.
   * @param n number of points on each side
   * @param angle allowed apex angle
   * @return the number of congruence classes
   */
  public static Z congruences(final long n, final Angle angle) {
    final Set<LongOrderedPair> lengths = new HashSet<>();
    shapes(0, Math.toIntExact(n - 1), angle, (r, s, units, ha, hb, ka, kb) -> {
      final long x = (ha + kb) / 2;
      final long y = (hb - ka) / 2;
      lengths.add(new LongOrderedPair(x * x + y * y, (long) ka * ka + (long) kb * kb));
    });
    return Z.valueOf(lengths.size());
  }
}
