package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A180570 Triangle read by rows: T(n,k) is the number of unordered pairs of vertices at distance k in the graph \|/_\/_\/_..._\/_\|/ having n nodes on the horizontal path. The entries in row n are the coefficients of the Wiener polynomial of the graph.
 * @author Gregory Morse
 */
public class A180570 extends LambdaTable {

  /** Construct the sequence. */
  public A180570() {
    super(2, 2, n -> new Integer[] {1, n + 1}, (n, k) -> Z.valueOf(k == 1 ? 3L * n + 1 : k == 2 ? 6L * n : 9L * (n + 2 - k)));
  }
}
