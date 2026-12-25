package irvine.oeis.a299;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A299768 Triangle read by rows: T(n,k) = sum of all squares of the parts k in all partitions of n, with n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A299768 extends LambdaTriangle {

  /** Construct the sequence. */
  public A299768() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.count(n, k).multiply((long) k * k));
  }
}
