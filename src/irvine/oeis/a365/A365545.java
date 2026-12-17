package irvine.oeis.a365;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A365545 Triangle read by rows where T(n,k) is the number of strict integer partitions of n with exactly k distinct non-subset-sums.
 * @author Gregory Morse
 */
public class A365545 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A365545() {
    super(0, true, (n, p) -> n - subsetSums(p));
  }
}
