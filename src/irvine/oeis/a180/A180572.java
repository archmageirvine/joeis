package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.a143.A143939;
import irvine.oeis.triangle.LambdaTable;

/**
 * A180572 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in the circular ladder P_2 X C_n (also called a prism), where P_2 is the path graph on 2 nodes and C_n is the cycle graph on n nodes.
 * @author Gregory Morse
 */
public class A180572 extends LambdaTable {

  /** Construct the sequence. */
  public A180572() {
    super(3, 3, n -> new Integer[] {1, n / 2 + 1}, (n, k) -> Z.valueOf((k == 1 ? n : 0) + 2 * A143939.pairs(n, k) + 2 * A143939.pairs(n, k - 1)));
  }
}
