package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.a143.A143370;
import irvine.oeis.triangle.LambdaTable;

/**
 * A180568 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the grid P_3 x P_n (1&lt;=k&lt;=n+1), where P_j denotes the path graph on j nodes.
 * @author Gregory Morse
 */
public class A180568 extends LambdaTable {

  /** Construct the sequence. */
  public A180568() {
    super(1, 1, n -> new Integer[] {1, n + 1}, (n, k) -> Z.valueOf(A143370.grid(n, 3, k)));
  }
}
