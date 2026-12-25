package irvine.oeis.a194;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A194812 Square array read by antidiagonals: T(n,k) = number of parts of size k in the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A194812 extends LambdaTriangle {

  /** Construct the sequence. */
  public A194812() {
    super(1, 1, 1, (n, k) -> LastPartitionSection.count(n - k + 1, k));
  }
}
