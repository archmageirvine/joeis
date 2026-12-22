package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A225233 Triangle read by rows: T(n, k) = (2*n + 2 - k)*k, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A225233 extends LambdaTable {

  /** Construct the sequence. */
  public A225233() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> Z.TWO.multiply(n).add(2).subtract(k).multiply(k));
  }
}
