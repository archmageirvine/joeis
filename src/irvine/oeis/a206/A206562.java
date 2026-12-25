package irvine.oeis.a206;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A206562 Triangle read by rows: T(n,k) = sum of all parts &gt;= k in the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A206562 extends LambdaTriangle {

  /** Construct the sequence. */
  public A206562() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.sum(n, k, n, 1, true));
  }
}
