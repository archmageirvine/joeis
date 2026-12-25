package irvine.oeis.a210;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A210947 Triangle read by rows: T(n,k) = total number of parts &lt;= k of all partitions of n.
 * @author Gregory Morse
 */
public class A210947 extends LambdaTriangle {

  /** Construct the sequence. */
  public A210947() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.sum(n, 1, k, 1, false));
  }
}
