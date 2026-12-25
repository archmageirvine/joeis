package irvine.oeis.a194;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A194705 Triangle read by rows: T(k,m) = number of occurrences of k in the last section of the set of partitions of (5 + m).
 * @author Gregory Morse
 */
public class A194705 extends LambdaTriangle {

  /** Construct the sequence. */
  public A194705() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(k + 5, n));
  }
}
