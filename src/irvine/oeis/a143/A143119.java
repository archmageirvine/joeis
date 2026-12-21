package irvine.oeis.a143;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A143119 Triangle read by rows, A051731 * A026741, with 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143119 extends LambdaTable {

  /** Construct the sequence. */
  public A143119() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> !Z.valueOf(n).mod(Z.valueOf(k)).isZero() ? Z.ZERO : new Q(k, 2).num());
  }
}
