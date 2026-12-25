package irvine.oeis.a208;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A208475 Triangle read by rows: T(n,k) = total sum of odd/even parts &gt;= k in all partitions of n, if k is odd/even.
 * @author Gregory Morse
 */
public class A208475 extends LambdaTriangle {

  /** Construct the sequence. */
  public A208475() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.sum(n, k, n, 2, true));
  }
}
