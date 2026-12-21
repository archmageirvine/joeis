package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143942 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in a linear chain of n squares joined at vertices (i.e., joined like &lt;&gt;&lt;&gt;&lt;&gt;...&lt;&gt;; here &lt;&gt; is a square!); 1 &lt;= k &lt;= 2n.
 * @author Gregory Morse
 */
public class A143942 extends LambdaTable {

  /** Construct the sequence. */
  public A143942() {
    super(1, 1, n -> new Integer[] {1, 2 * n}, (n, k) -> Z.valueOf(k == 1 ? 4L * n : k == 2 ? 6L * n - 4 : (k & 1) == 0 ? 5L * (n - k / 2) + 1 : 4L * (n - k / 2)));
  }
}
