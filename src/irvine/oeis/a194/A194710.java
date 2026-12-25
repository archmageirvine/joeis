package irvine.oeis.a194;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A194710 Triangle read by rows: T(k,m) = number of occurrences of k in the last section of the set of partitions of (10 + m).
 * @author Gregory Morse
 */
public class A194710 extends LambdaTriangle {

  /** Construct the sequence. */
  public A194710() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(k + 10, n));
  }
}
