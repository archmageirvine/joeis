package irvine.oeis.a207;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTable;

/**
 * A207645 Triangle where T(n,k) = Product_{j=1..k} floor(n/j - 1), as read by rows n&gt;=0, columns k=0..[n/2].
 * @author Gregory Morse
 */
public class A207645 extends LambdaTable {

  /** Construct the sequence. */
  public A207645() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) -> Integers.SINGLETON.product(1, k, j -> new Q(n, j).subtract(1).floor()));
  }
}
