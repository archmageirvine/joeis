package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143944 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k from each other in the grid P_n X P_n (1 &lt;= k &lt;= 2n-2), where P_n is the path graph on n vertices.
 * @author Gregory Morse
 */
public class A143944 extends LambdaTable {

  /** Construct the sequence. */
  public A143944() {
    super(2, 2, n -> new Integer[] {1, 2 * n - 2}, (n, k) -> Z.valueOf(A143370.grid(n, n, k)));
  }
}
