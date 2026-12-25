package irvine.oeis.a194;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A194706 Triangle read by rows: T(k,m) = number of occurrences of k in the last section of the set of partitions of (6 + m).
 * @author Gregory Morse
 */
public class A194706 extends LambdaTriangle {

  /** Construct the sequence. */
  public A194706() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(k + 6, n));
  }
}
