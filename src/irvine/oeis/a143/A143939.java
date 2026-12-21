package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143939 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in the cycle C_n (1 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A143939 extends LambdaTable {

  /** Count unordered pairs at positive distance k on an n-cycle. */
  public static long pairs(final int n, final int k) {
    return k <= 0 || k > n / 2 ? 0 : 2 * k == n ? n / 2 : n;
  }

  /** Construct the sequence. */
  public A143939() {
    super(2, 2, n -> new Integer[] {1, n / 2}, (n, k) -> Z.valueOf(pairs(n, k)));
  }
}
