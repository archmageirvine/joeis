package irvine.oeis.a264;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A264405 Triangle read by rows: T(n,k) is the number of integer partitions of n having k repeated parts (each occurrence is counted).
 * @author Gregory Morse
 */
public class A264405 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A264405() {
    super(0, 0, 0, 1, 1, 1, n -> n, false, (p, m) -> m >= 2 ? m : 0);
  }
}
