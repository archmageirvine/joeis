package irvine.oeis.a255;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A255768 Triangle read by rows: T(n,k) = total number of parts in all partitions of n into k distinct parts.
 * @author Gregory Morse
 */
public class A255768 extends LambdaTable {

  /** Construct the sequence. */
  public A255768() {
    super(1, 1, n -> new Integer[] {1, width(n)}, new Totals()::get);
  }

  private static int width(final int n) {
    return (Functions.SQRT.i(8L * n + 1) - 1) / 2;
  }

  private static final class Totals {
    private Z[][] mTotal = new Z[0][];

    private Z get(final int n, final int k) {
      if (mTotal.length == 0 || n >= mTotal[0].length) {
        extend(Math.max(8, 2 * n));
      }
      return mTotal[k][n];
    }

    private void extend(final int limit) {
      final int width = width(limit);
      final Z[][] counts = new Z[width + 1][limit + 1];
      mTotal = new Z[width + 1][limit + 1];
      for (int k = 0; k <= width; ++k) {
        Arrays.fill(counts[k], Z.ZERO);
        Arrays.fill(mTotal[k], Z.ZERO);
      }
      counts[0][0] = Z.ONE;
      for (int p = 1; p <= limit; ++p) {
        for (int k = Math.min(p, width); k > 0; --k) {
          // For each residue, track only partitions containing the new size p.
          for (int r = 0; r < p && r + p <= limit; ++r) {
            Z ways = Z.ZERO;
            Z total = Z.ZERO;
            for (int n = r + p; n <= limit; n += p) {
              ways = ways.add(counts[k - 1][n - p]);
              total = total.add(mTotal[k - 1][n - p]).add(ways);
              counts[k][n] = counts[k][n].add(ways);
              mTotal[k][n] = mTotal[k][n].add(total);
            }
          }
        }
      }
    }
  }
}
