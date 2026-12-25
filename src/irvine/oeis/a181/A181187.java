package irvine.oeis.a181;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PartitionPartCounts;

/**
 * A181187 Triangle read by rows: T(n,k) = sum of k-th largest elements in all partitions of n.
 * @author Gregory Morse
 */
public class A181187 extends LambdaTriangle {

  /** Construct the sequence. */
  public A181187() {
    super(1, 1, 1, (n, k) -> PartitionPartCounts.sum(n, k, n, 1, false));
  }
}
