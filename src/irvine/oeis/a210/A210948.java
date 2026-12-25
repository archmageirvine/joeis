package irvine.oeis.a210;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A210948 Triangle read by rows: T(n,k) = sum of all parts &lt;= k of all partitions of n.
 * @author Gregory Morse
 */
public class A210948 extends LambdaTriangle {

  /** Construct the sequence. */
  public A210948() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.sum(n, 1, k, 1, true));
  }
}
