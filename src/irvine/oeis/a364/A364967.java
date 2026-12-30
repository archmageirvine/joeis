package irvine.oeis.a364;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A364967 Number T(n,k) of permutations of [n] for which the difference between the longest and the shortest cycle length is k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,n-2), read by rows.
 * @author Gregory Morse
 */
public class A364967 extends BaseTriangle {

  private Z[][] mCounts = new Z[0][];

  /** Construct the sequence. */
  public A364967() {
    super(0, 0, 0, n -> Math.max(1, n - 1));
  }

  private void build(final int limit) {
    mCounts = new Z[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      mCounts[n] = new Z[Math.max(1, n)];
      Arrays.fill(mCounts[n], Z.ZERO);
    }
    mCounts[0][0] = Z.ONE;
    final Z[][] counts = new Z[limit + 1][];
    for (int high = 1; high <= limit; ++high) {
      counts[high] = new Z[limit + 1];
      Arrays.fill(counts[high], Z.ZERO);
      // Choose j disjoint cycles of length high on n labels.
      final Z[][] choose = new Z[limit + 1][];
      for (int n = high; n <= limit; ++n) {
        final Z[] row = new Z[n / high + 1];
        row[1] = n == high ? Functions.FACTORIAL.z(high - 1) : choose[n - 1][1].multiply(n).divide(n - high);
        for (int j = 2; j < row.length; ++j) {
          row[j] = row[1].multiply(choose[n - high][j - 1]).divide(j);
        }
        choose[n] = row;
      }
      // Descend in n so that counts[low][n] initially uses only shorter cycles.
      for (int n = limit; n >= high; --n) {
        for (int r = n - high, j = 1; r >= 0; r -= high, ++j) {
          final Z ways = choose[n][j];
          if (r == 0) {
            counts[high][n] = ways;
            mCounts[n][0] = mCounts[n][0].add(ways);
          } else {
            for (int low = 1; low < high && low <= r; ++low) {
              if (!counts[low][r].isZero()) {
                final Z add = ways.multiply(counts[low][r]);
                counts[low][n] = counts[low][n].add(add);
                mCounts[n][high - low] = mCounts[n][high - low].add(add);
              }
            }
          }
        }
      }
    }
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n >= mCounts.length) {
      build(n + 15);
    }
    return mCounts[n][k];
  }
}
