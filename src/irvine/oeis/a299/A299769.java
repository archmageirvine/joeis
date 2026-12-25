package irvine.oeis.a299;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A299769 Triangle read by rows: T(n,k) is the sum of all squares of the parts k in the last section of the set of partitions of n, with n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A299769 extends LambdaTriangle {

  /** Construct the sequence. */
  public A299769() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(n, k).multiply((long) k * k));
  }
}
