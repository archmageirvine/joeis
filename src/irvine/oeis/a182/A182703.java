package irvine.oeis.a182;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.LastPartitionSection;

/**
 * A182703 Triangle read by rows: T(n,k) = number of occurrences of k in the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A182703 extends LambdaTriangle {

  /** Construct the sequence. */
  public A182703() {
    super(1, 1, 1, LastPartitionSection::count);
  }
}
