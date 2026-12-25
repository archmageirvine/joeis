package irvine.oeis.a210;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A210956 Triangle read by rows: T(n,k) = sum of all parts &lt;= k in the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A210956 extends LambdaTriangle {

  /** Construct the sequence. */
  public A210956() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.sum(n, 1, k, 1, true));
  }
}
