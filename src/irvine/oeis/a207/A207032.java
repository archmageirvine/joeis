package irvine.oeis.a207;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A207032 Triangle read by rows: T(n,k) = number of odd/even parts &gt;= k in the last section of the set of partitions of n, if k is odd/even.
 * @author Gregory Morse
 */
public class A207032 extends LambdaTriangle {

  /** Construct the sequence. */
  public A207032() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.sum(n, k, n, 2, false));
  }
}
