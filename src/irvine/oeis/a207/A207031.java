package irvine.oeis.a207;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A207031 Triangle read by rows: T(n,k) = sum of all parts of the k-th column of the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A207031 extends LambdaTriangle {

  /** Construct the sequence. */
  public A207031() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.sum(n, k, n, 1, false));
  }
}
