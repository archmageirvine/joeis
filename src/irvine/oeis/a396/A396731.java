package irvine.oeis.a396;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A396731 Triangle read by rows: T(n,k) = A181187(n,k) + A138785(n,k), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A396731 extends LambdaTriangle {

  /** Construct the sequence. */
  public A396731() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.sum(n, k, n, 1, false).add(PartitionPartCounts.count(n, k).multiply(k)));
  }
}
