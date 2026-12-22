package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A209297 Triangle read by rows: T(n,k) = k*n + k - n, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A209297 extends LambdaTable {

  /** Construct the sequence. */
  public A209297() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Z.valueOf(k).subtract(1).multiply(Z.valueOf(n).add(1)).add(1));
  }
}
