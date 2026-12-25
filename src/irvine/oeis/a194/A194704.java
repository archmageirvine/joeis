package irvine.oeis.a194;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A194704 Triangle read by rows: T(k,m) = number of occurrences of k in the last section of the set of partitions of (4 + m).
 * @author Gregory Morse
 */
public class A194704 extends LambdaTriangle {

  /** Construct the sequence. */
  public A194704() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(k + 4, n));
  }
}
