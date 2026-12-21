package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A180856 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the Moebius ladder M(n) (entries in row n are the coefficients of the corresponding Wiener polynomial). The Moebius ladder M(n) (n&gt;=3) is the graph obtained from the cycle graph C(2n) by adding new edges joining each pair of opposite nodes.
 * @author Gregory Morse
 */
public class A180856 extends LambdaTable {

  /** Construct the sequence. */
  public A180856() {
    super(3, 3, n -> new Integer[] {1, (n + 1) / 2}, (n, k) -> Z.valueOf(k == 1 ? 3L * n : 2 * k > n ? 2L * n : 4L * n));
  }
}
