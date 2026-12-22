package irvine.oeis.a239;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A239287 Triangle T(n,k), 0 &lt;= k &lt;= n, read by rows: T(n,k) = floor(n/2) - min(k,n-k).
 * @author Gregory Morse
 */
public class A239287 extends LambdaTable {

  /** Construct the sequence. */
  public A239287() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> new Q(n, 2).floor().subtract(Z.valueOf(k).min(Z.valueOf(n).subtract(k))));
  }
}
