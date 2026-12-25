package irvine.oeis.a206;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A206563 Triangle read by rows: T(n,k) = number of odd/even parts &gt;= k in all partitions of n, if k is odd/even.
 * @author Gregory Morse
 */
public class A206563 extends LambdaTriangle {

  /** Construct the sequence. */
  public A206563() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.sum(n, k, n, 2, false));
  }
}
