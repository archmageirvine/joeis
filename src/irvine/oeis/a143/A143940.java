package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143940 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in a linear chain of n triangles (i.e., joined like VVV..VV; here V is a triangle!), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A143940 extends LambdaTable {

  /** Construct the sequence. */
  public A143940() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> Z.valueOf(k == 1 ? 3L * n : 4L * (n - k + 1)));
  }
}
