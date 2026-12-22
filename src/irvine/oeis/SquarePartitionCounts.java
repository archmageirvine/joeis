package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts partitions by the side of their smallest containing square.
 * @author Gregory Morse
 */
public final class SquarePartitionCounts {
  private Z[][] mExact = {};

  private void update(final int n) {
    if (n < mExact.length) {
      return;
    }
    final int limit = Math.max(n, mExact.length + mExact.length / 2);
    final Z[][] exact = new Z[limit + 1][limit + 1];
    final Z[] p = new Z[limit + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    for (int i = 0; i <= limit; ++i) {
      exact[i][0] = p[i];
    }
    // Advance [2m choose m]_q by (1-q^(2m-1))(1-q^(2m))/(1-q^m)^2.
    for (int m = 1; m <= limit; ++m) {
      final Z[] previous = p.clone();
      for (int i = limit; i >= 2 * m - 1; --i) {
        p[i] = p[i].subtract(p[i - 2 * m + 1]);
      }
      for (int i = limit; i >= 2 * m; --i) {
        p[i] = p[i].subtract(p[i - 2 * m]);
      }
      for (int i = m; i <= limit; ++i) {
        p[i] = p[i].add(p[i - m]);
      }
      for (int i = m; i <= limit; ++i) {
        p[i] = p[i].add(p[i - m]);
      }
      for (int i = 0; i <= limit; ++i) {
        exact[i][m] = i < m ? Z.ZERO : p[i].subtract(previous[i]);
      }
    }
    mExact = exact;
  }

  /**
   * Count partitions with a given minimum square side.
   * @param n size of the partition
   * @param side minimum square side
   * @return the number of partitions
   */
  public Z count(final int n, final int side) {
    if (side > n) {
      return Z.ZERO;
    }
    update(n);
    return mExact[n][side];
  }

  /**
   * Sum the minimum square side lengths of all partitions.
   * @param n size of the partitions
   * @return the sum of side lengths
   */
  public Z total(final long n) {
    final int size = Math.toIntExact(n);
    update(size);
    Z sum = Z.ZERO;
    for (int side = 1; side <= size; ++side) {
      sum = sum.add(mExact[size][side].multiply(side));
    }
    return sum;
  }
}
