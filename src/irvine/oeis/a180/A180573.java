package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.a143.A143939;
import irvine.oeis.triangle.LambdaTable;

/**
 * A180573 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in the sun graph on 2n nodes. The sun graph on 2n nodes is obtained by attaching n pendant edges to the cycle graph on n nodes.
 * @author Gregory Morse
 */
public class A180573 extends LambdaTable {

  /** Construct the sequence. */
  public A180573() {
    super(3, 3, n -> new Integer[] {1, n / 2 + 2}, (n, k) -> Z.valueOf((k == 1 ? n : 0) + A143939.pairs(n, k) + 2 * A143939.pairs(n, k - 1) + A143939.pairs(n, k - 2)));
  }
}
