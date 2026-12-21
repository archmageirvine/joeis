package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.a143.A143939;
import irvine.oeis.triangle.LambdaTable;

/**
 * A180575 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the prism graph C_n X P_3 with the edges of the outer cycle removed (called a web graph). Equivalently, the graph is obtained by attaching a pendant edge to each node of the outer cycle of the circular ladder (prism) C_n X P_2. C_n denotes the cycle graph on n nodes and P_n denotes the path graph on n nodes.
 * @author Gregory Morse
 */
public class A180575 extends LambdaTable {

  /** Construct the sequence. */
  public A180575() {
    super(3, 3, n -> new Integer[] {1, n / 2 + 2}, (n, k) -> Z.valueOf((k == 1 ? 2L * n : k == 2 ? n : 0) + 2 * A143939.pairs(n, k) + 4 * A143939.pairs(n, k - 1) + 3 * A143939.pairs(n, k - 2)));
  }
}
