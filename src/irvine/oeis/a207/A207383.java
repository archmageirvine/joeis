package irvine.oeis.a207;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A207383 Triangle read by rows: T(n,k) is the sum of parts of size k in the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A207383 extends LambdaTriangle {

  /** Construct the sequence. */
  public A207383() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(n, k).multiply(k));
  }
}
