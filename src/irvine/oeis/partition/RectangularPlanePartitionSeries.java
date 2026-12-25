package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.PlanePartitionHooks;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficient counts for plane partitions with rectangular or staircase support.
 * @author Gregory Morse
 */
public class RectangularPlanePartitionSeries extends Sequence0 {

  /** Shape and monotonicity conditions. */
  public enum Mode {
    /** A rectangle with weakly decreasing rows and columns. */
    WEAK,
    /** A rectangle with strictly decreasing rows and columns. */
    STRICT,
    /** A rectangle strict in its columns only. */
    SEMISTANDARD,
    /** A square with strictly decreasing rows and columns. */
    SQUARE_STRICT,
    /** A rectangle with pairwise distinct entries. */
    DISTINCT,
    /** A square with pairwise distinct entries. */
    SQUARE_DISTINCT,
    /** A staircase with pairwise distinct entries. */
    STAIRCASE_DISTINCT
  }

  private final Mode mMode;
  private final int mRows;
  private Z[] mValues = {};
  private int mN = -1;

  /**
   * Construct the series.
   * @param mode counting rule
   * @param rows specified number of rows, or zero to vary the number of rows
   */
  protected RectangularPlanePartitionSeries(final Mode mode, final int rows) {
    mMode = mode;
    mRows = rows;
  }

  private long shift(final int r, final int c) {
    final long area = (long) r * c;
    switch (mMode) {
      case WEAK:
        return area;
      case SEMISTANDARD:
        return area * (r + 1) / 2;
      default:
        return area * (r + c) / 2;
    }
  }

  private void rectangles(final Z[] sum, final int n) {
    final boolean ordinaryRow = mRows == 0 && (mMode == Mode.WEAK || mMode == Mode.SEMISTANDARD);
    final int start = mRows == 0 ? ordinaryRow ? 2 : 1 : mRows;
    if (ordinaryRow) {
      for (int j = 1; j <= n; ++j) {
        final Z p = Functions.PARTITIONS.z(j);
        sum[j] = sum[j].add(mMode == Mode.WEAK ? p.multiply2().subtract(1) : p);
      }
    }
    for (int r = start; mRows == 0 || r == start; ++r) {
      final boolean symmetric = mRows == 0 && mMode != Mode.SEMISTANDARD;
      final int first = symmetric ? r : 1;
      if (shift(r, first) > n) {
        break;
      }
      final Z[] a = PlanePartitionHooks.unit(n - (int) shift(r, first));
      for (int c = 1; c < first; ++c) {
        for (int i = 0; i < r; ++i) {
          PlanePartitionHooks.geometric(a, c + i, a.length - 1);
        }
      }
      for (int c = first; shift(r, c) <= n; ++c) {
        final int w = (int) shift(r, c);
        for (int i = 0; i < r; ++i) {
          PlanePartitionHooks.geometric(a, c + i, n - w);
        }
        for (int j = w; j <= n; ++j) {
          sum[j] = sum[j].add(symmetric && c != r ? a[j - w].multiply2() : a[j - w]);
        }
      }
    }
  }

  private static void squares(final Z[] sum, final int n) {
    final Z[] a = PlanePartitionHooks.unit(n);
    for (int r = 1; (long) r * r * r <= n; ++r) {
      final int w = r * r * r;
      for (int j = r; j < 2 * r - 1; ++j) {
        PlanePartitionHooks.geometric(a, j, n - w);
        PlanePartitionHooks.geometric(a, j, n - w);
      }
      PlanePartitionHooks.geometric(a, 2 * r - 1, n - w);
      for (int j = w; j <= n; ++j) {
        sum[j] = sum[j].add(a[j - w]);
      }
    }
  }

  private Z arrangements(final int size) {
    if (mMode == Mode.STAIRCASE_DISTINCT) {
      final int r = (int) Math.sqrt(2L * size);
      if (r * (r + 1) / 2 != size) {
        return Z.ZERO;
      }
      final int[] p = new int[r];
      for (int k = 0; k < r; ++k) {
        p[k] = r - k;
      }
      return PlanePartitionHooks.standard(p);
    }
    Z result = Z.ZERO;
    for (int r = 1; r * r <= size; ++r) {
      if (size % r == 0) {
        final int c = size / r;
        if (mMode == Mode.DISTINCT || r == c) {
          final int[] p = new int[r];
          Arrays.fill(p, c);
          final Z count = PlanePartitionHooks.standard(p);
          result = result.add(r == c ? count : count.multiply2());
        }
      }
    }
    return result;
  }

  private void distinct(final Z[] sum, final int n) {
    final Z[] a = PlanePartitionHooks.unit(n);
    for (int size = 1; (long) size * (size + 1) / 2 <= n; ++size) {
      final int w = size * (size + 1) / 2;
      PlanePartitionHooks.geometric(a, size, n - w);
      final Z count = arrangements(size);
      if (!count.isZero()) {
        for (int j = w; j <= n; ++j) {
          sum[j] = sum[j].add(a[j - w].multiply(count));
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mValues.length) {
      final int n = Math.max(31, 2 * mValues.length - 1);
      final Z[] sum = PlanePartitionHooks.unit(n);
      if (mRows != 0) {
        sum[0] = Z.ZERO;
      }
      switch (mMode) {
        case SQUARE_STRICT:
          squares(sum, n);
          break;
        case DISTINCT:
        case SQUARE_DISTINCT:
        case STAIRCASE_DISTINCT:
          distinct(sum, n);
          break;
        default:
          rectangles(sum, n);
          break;
      }
      mValues = sum;
    }
    return mValues[mN];
  }
}
