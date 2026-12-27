package irvine.oeis.a060;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.DirectArray;

/**
 * A060244 Triangle a(n,k) of bipartite partitions of n objects into parts &gt;1, k of which are black.
 * @author Sean A. Irvine
 */
public class A060244 extends Sequence0 implements DirectArray {

  private final int mMin;
  private int mN = -1;
  private int mM = 0;
  private Z[] mRow;

  A060244(final int min) {
    mMin = min;
  }

  /** Construct the sequence. */
  public A060244() {
    this(2);
  }

  // Unbounded knapsack by total size and number of black objects.
  private Z[] row(final int n) {
    final Z[][] counts = new Z[n + 1][];
    for (int i = 0; i <= n; ++i) {
      counts[i] = new Z[i + 1];
      Arrays.fill(counts[i], Z.ZERO);
    }
    counts[0][0] = Z.ONE;
    for (int size = mMin; size <= n; ++size) {
      for (int black = 0; black <= size; ++black) {
        for (int i = size; i <= n; ++i) {
          for (int j = 0; j <= i - size; ++j) {
            counts[i][j + black] = counts[i][j + black].add(counts[i - size][j]);
          }
        }
      }
    }
    return counts[n];
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      mRow = row(++mN);
      mM = 0;
    }
    return mRow[mM];
  }

  @Override
  public Z a(final long n, final long k) {
    if (k < 0 || k > n) {
      return Z.ZERO;
    }
    return (n == mN ? mRow : row(Math.toIntExact(n)))[(int) k];
  }
}
