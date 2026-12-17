package irvine.oeis.a365;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A365832 Triangle read by rows where T(n,k) is the number of strict integer partitions of n with k distinct sums of nonempty subsets.
 * @author Gregory Morse
 */
public class A365832 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A365832() {
    super(0, true, (n, p) -> subsetSums(p));
  }
}
