package irvine.oeis.a388;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A388710 Triangle read by rows where T(n,k) is the number of integer partitions of n into k parts, none of which is less than its own multiplicity.
 * @author Gregory Morse
 */
public class A388710 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A388710() {
    super(0, 0, 0, 1, 1, 1, n -> n, false, (p, m) -> m <= p ? m : -1);
  }
}
