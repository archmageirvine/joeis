package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143937 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in a benzenoid consisting of a linear chain of n hexagons (1 &lt;= k &lt;= 2n+1).
 * @author Gregory Morse
 */
public class A143937 extends LambdaTable {

  /** Construct the sequence. */
  public A143937() {
    super(1, 1, n -> new Integer[] {1, 2 * n + 1}, (n, k) -> Z.valueOf(k == 1 ? 5L * n + 1 : k == 3 ? 9L * n - 6 : 8L * (n - k / 2) + ((k & 1) == 0 ? 6 : 2)));
  }
}
