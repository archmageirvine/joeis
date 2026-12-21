package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143370 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in the grid P_2 x P_n (1 &lt;= k &lt;= n). P_m is the path graph on m vertices.
 * @author Gregory Morse
 */
public class A143370 extends LambdaTable {

  /** Count unordered vertex pairs at distance k in an n by m grid. */
  public static long grid(final int n, final int m, final int k) {
    long sum = 0;
    for (int j = Math.max(0, k - n + 1); j <= Math.min(k, m - 1); ++j) {
      sum += (j == 0 || j == k ? 1L : 2L) * (m - j) * (n - k + j);
    }
    return sum;
  }

  /** Construct the sequence. */
  public A143370() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> Z.valueOf(grid(n, 2, k)));
  }
}
