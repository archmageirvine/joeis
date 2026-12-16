package irvine.oeis.a087;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;
import irvine.util.string.StringUtils;

/**
 * A087783 Array T(n,k) (n &gt;= 1, k &gt;= 1) read by antidiagonals, giving number of ways of arranging the numbers 1 ... mn into an m X n array so there is exactly one local maximum.
 * @author Sean A. Irvine
 */
public class A087783 extends Sequence1 {

  // Cf. A087518.

  private final boolean mVerbose = "true".equals(System.getProperty("oeis.verbose"));
  private final Map<Long, Z> mCache = new HashMap<>();

  // Antidiagonal enumeration.
  private int mDiagonal = 1;
  private int mRow = 0;

  private int mRows;
  private int mCols;

  /*
   * Transform a subset mask by one of the symmetries of the grid.
   *
   * Rectangles: 4 symmetries.
   * Squares: 8 symmetries.
   */
  private long transform(final long mask, final int symmetry) {
    long result = 0;
    long remaining = mask;

    while (remaining != 0) {
      final int v = Long.numberOfTrailingZeros(remaining);
      remaining &= remaining - 1;

      final int r = v / mCols;
      final int c = v % mCols;

      final int rr;
      final int cc;

      switch (symmetry) {
        case 0: // Identity
          rr = r;
          cc = c;
          break;
        case 1: // Reflect rows
          rr = mRows - 1 - r;
          cc = c;
          break;
        case 2: // Reflect columns
          rr = r;
          cc = mCols - 1 - c;
          break;
        case 3: // Reflect both
          rr = mRows - 1 - r;
          cc = mCols - 1 - c;
          break;
        case 4: // Transpose
          rr = c;
          cc = r;
          break;
        case 5: // Rotate 90 degrees
          rr = c;
          cc = mCols - 1 - r;
          break;
        case 6: // Rotate 270 degrees
          rr = mRows - 1 - c;
          cc = r;
          break;
        default: // Reflect across the other diagonal
          rr = mRows - 1 - c;
          cc = mCols - 1 - r;
          break;
      }

      result |= 1L << (rr * mCols + cc);
    }

    return result;
  }

  /*
   * Return the canonical representative of a subset
   * under the symmetries of the grid.
   */
  private long canonical(final long mask) {
    long best = mask;
    final int symmetries = mRows == mCols ? 8 : 4;

    for (int s = 1; s < symmetries; ++s) {
      final long t = transform(mask, s);
      if (t < best) {
        best = t;
      }
    }
    return best;
  }

  /*
   * Return the distinct symmetric images of a mask.
   */
  private long[] orbit(final long mask) {
    final long[] images = new long[8];
    int count = 0;
    final int symmetries = mRows == mCols ? 8 : 4;

    for (int s = 0; s < symmetries; ++s) {
      final long t = transform(mask, s);
      boolean found = false;
      for (int j = 0; j < count; ++j) {
        if (images[j] == t) {
          found = true;
          break;
        }
      }
      if (!found) {
        images[count++] = t;
      }
    }

    final long[] result = new long[count];
    System.arraycopy(images, 0, result, 0, count);
    return result;
  }

  /*
   * Calculate the number of connected growth orderings
   * of the mRows X mCols grid.
   */
  private Z count() {
    final int m = mRows * mCols;
    if (m > 63) {
      throw new UnsupportedOperationException("Too many cells");
    }

    final long full = m == 63 ? Long.MAX_VALUE : (1L << m) - 1;

    // Adjacency mask for each grid vertex.
    final LongDynamicLongArray adj = new LongDynamicLongArray();

    for (int r = 0; r < mRows; ++r) {
      for (int c = 0; c < mCols; ++c) {
        final int v = r * mCols + c;

        if (r > 0) {
          adj.set(v, adj.get(v) | 1L << (v - mCols));
        }
        if (r + 1 < mRows) {
          adj.set(v, adj.get(v) | 1L << (v + mCols));
        }
        if (c > 0) {
          adj.set(v, adj.get(v) | 1L << (v - 1));
        }
        if (c + 1 < mCols) {
          adj.set(v, adj.get(v) | 1L << (v + 1));
        }
      }
    }

    /*
     * Store one representative per symmetry orbit.
     * The value counts growth orderings of that
     * particular representative.
     */
    HashMap<Long, Z> currentDp = new HashMap<>();

    for (int v = 0; v < m; ++v) {
      final long mask = 1L << v;
      currentDp.put(canonical(mask), Z.ONE);
    }

    // Grow connected subsets one vertex at a time.
    for (int k = 1; k < m; ++k) {
      if (mVerbose) {
        StringUtils.message(mRows + "x" + mCols
          + " growing " + k + "/" + m
          + " size=" + currentDp.size());
      }

      final HashMap<Long, Z> nextDp = new HashMap<>();

      for (final Map.Entry<Long, Z> e : currentDp.entrySet()) {
        final long representative = e.getKey();
        final Z ways = e.getValue();

        // Consider every distinct subset in the orbit.
        for (final long mask : orbit(representative)) {

          // Find all vertices adjacent to the subset.
          long candidates = 0;
          long remaining = mask;

          while (remaining != 0) {
            final int v = Long.numberOfTrailingZeros(remaining);
            candidates |= adj.get(v);
            remaining &= remaining - 1;
          }

          candidates &= ~mask;

          // Add each possible adjacent vertex.
          while (candidates != 0) {
            final int v = Long.numberOfTrailingZeros(candidates);
            final long nextMask = mask | (1L << v);
            candidates &= candidates - 1;

            /*
             * Only accumulate transitions into canonical
             * target subsets.
             */
            if (canonical(nextMask) == nextMask) {
              nextDp.merge(nextMask, ways, Z::add);
            }
          }
        }
      }

      currentDp = nextDp;
    }

    return currentDp.get(full);
  }

  @Override
  public Z next() {
    ++mRow;
    if (mRow > mDiagonal) {
      ++mDiagonal;
      mRow = 1;
    }
    final int rows = mRow;
    final int cols = mDiagonal + 1 - mRow;
    // Canonicalize the dimensions using T(m,n) = T(n,m).
    final int lo = Math.min(rows, cols);
    final int hi = Math.max(rows, cols);
    final long key = ((long) lo << 32) | hi;
    final Z cached = mCache.get(key);
    if (cached != null) {
      return cached;
    }
    mRows = lo;
    mCols = hi;
    final Z result = count();
    mCache.put(key, result);
    return result;
  }
}
