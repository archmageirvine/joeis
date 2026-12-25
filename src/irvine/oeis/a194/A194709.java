package irvine.oeis.a194;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A194709 Triangle read by rows: T(k,m) = number of occurrences of k in the last section of the set of partitions of (9 + m).
 * @author Gregory Morse
 */
public class A194709 extends LambdaTriangle {

  /** Construct the sequence. */
  public A194709() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(k + 9, n));
  }
}
