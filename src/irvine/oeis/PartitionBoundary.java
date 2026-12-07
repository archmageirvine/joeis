package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.DirectArray;

/**
 * Counts partitions into distinct parts by the number of parts with fewer than two consecutive neighbors.
 * @author Gregory Morse
 */
public class PartitionBoundary extends AbstractSequence implements DirectArray {
  private final boolean mZeroAllowed;
  private final int mFixedColumn;
  private Z[][] mCoeffs = new Z[0][];
  private int mSize;
  private int mRow;
  private int mCol = -1;

  /**
   * Construct the triangle.
   * @param zeroAllowed whether zero is allowed as a part
   */
  public PartitionBoundary(final boolean zeroAllowed) {
    this(0, zeroAllowed, -1);
  }

  /**
   * Construct a fixed column.
   * @param offset first integer to partition
   * @param zeroAllowed whether zero is allowed as a part
   * @param column boundary size
   */
  public PartitionBoundary(final int offset, final boolean zeroAllowed, final int column) {
    super(offset);
    mZeroAllowed = zeroAllowed;
    mFixedColumn = column;
    mRow = column < 0 ? 0 : offset - 1;
  }

  private int maxBoundary(final int n) {
    int k = Functions.SQRT.i(4L * n / 3);
    if (mZeroAllowed) {
      while ((3L * (k + 1) * (k + 1) + 3) / 4 - k - 1 <= n) {
        ++k;
      }
    }
    return k;
  }

  private static Z[][] zeros(final int rows, final int cols) {
    final Z[][] a = new Z[rows][cols];
    for (final Z[] row : a) {
      Arrays.fill(row, Z.ZERO);
    }
    return a;
  }

  private void extend(final int size, final int column) {
    final int limit = mFixedColumn < 0 ? maxBoundary(size - 1) : Math.max(column, mFixedColumn);
    final Z[][] result = zeros(limit + 1, size);
    Z[][] previous = zeros(limit + 1, size);
    final Z[][] prefix = zeros(limit + 1, size);
    previous[0][0] = Z.ONE;
    result[0][0] = Z.ONE;
    // Subtract a staircase. Runs of consecutive distinct parts become
    // equal-value runs, contributing one or two boundary parts.
    for (int m = 1; ; ++m) {
      final long shift = (long) m * (m + (mZeroAllowed ? -1 : 1)) / 2;
      if (shift >= size) {
        break;
      }
      final int room = size - (int) shift;
      final Z[][] row = zeros(limit + 1, room);
      for (int k = 1; k <= Math.min(limit, m); ++k) {
        for (int n = 0; n < room; ++n) {
          // One smallest value plus F_(m-1), or a repeated smallest value
          // plus the accumulated x^j F_j for j <= m-2; then divide by 1-x^m.
          Z value = k < 2 ? Z.ZERO : prefix[k - 2][n];
          if (n >= m - 1) {
            value = value.add(previous[k - 1][n - m + 1]);
          }
          if (n >= m) {
            value = value.add(row[k][n - m]);
          }
          row[k][n] = value;
          result[k][n + (int) shift] = result[k][n + (int) shift].add(value);
        }
      }
      for (int k = 0; k <= Math.min(limit, m - 1); ++k) {
        for (int n = m - 1; n < room; ++n) {
          prefix[k][n] = prefix[k][n].add(previous[k][n - m + 1]);
        }
      }
      previous = row;
    }
    mCoeffs = result;
    mSize = size;
  }

  @Override
  public Z a(final long n, final long k) {
    if (n < 0 || k < 0 || k > maxBoundary(Math.toIntExact(n))) {
      return Z.ZERO;
    }
    if (n >= mSize || k >= mCoeffs.length) {
      int size = Math.max(mSize, 16);
      while (n >= size) {
        size = Math.multiplyExact(size, 2);
      }
      extend(size, Math.toIntExact(k));
    }
    return mCoeffs[Math.toIntExact(k)][Math.toIntExact(n)];
  }

  @Override
  public Z next() {
    if (mFixedColumn >= 0) {
      return a(++mRow, mFixedColumn);
    }
    if (++mCol > maxBoundary(mRow)) {
      ++mRow;
      mCol = 0;
    }
    return a(mRow, mCol);
  }
}
