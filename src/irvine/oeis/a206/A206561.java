package irvine.oeis.a206;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A206561 Triangle read by rows: T(n,k) = total sum of parts &gt;= k in all partitions of n.
 * @author Gregory Morse
 */
public class A206561 extends LambdaTriangle {

  /** Construct the sequence. */
  public A206561() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.sum(n, k, n, 1, true));
  }
}
