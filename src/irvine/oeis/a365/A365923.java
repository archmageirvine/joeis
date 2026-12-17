package irvine.oeis.a365;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A365923 Triangle read by rows where T(n,k) is the number of integer partitions of n with exactly k distinct non-subset-sums.
 * @author Gregory Morse
 */
public class A365923 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A365923() {
    super(0, false, (n, p) -> n - subsetSums(p));
  }
}
