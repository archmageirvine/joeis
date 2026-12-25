package irvine.oeis.a208;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A208476 Triangle read by rows: T(n,k) = total sum of odd/even parts &gt;= k in the last section of the set of partitions of n, if k is odd/even.
 * @author Gregory Morse
 */
public class A208476 extends LambdaTriangle {

  /** Construct the sequence. */
  public A208476() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.sum(n, k, n, 2, true));
  }
}
