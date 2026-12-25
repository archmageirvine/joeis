package irvine.oeis.a194;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A194707 Triangle read by rows: T(k,m) = number of occurrences of k in the last section of the set of partitions of (7 + m).
 * @author Gregory Morse
 */
public class A194707 extends LambdaTriangle {

  /** Construct the sequence. */
  public A194707() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(k + 7, n));
  }
}
