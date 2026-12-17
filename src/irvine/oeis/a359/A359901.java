package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A359901 Triangle read by rows where T(n,k) is the number of integer partitions of n with median k = 1..n.
 * @author Gregory Morse
 */
public class A359901 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A359901() {
    super(1, false, (n, p) -> (twiceMedian(p) & 1) == 0 ? twiceMedian(p) / 2 : -1);
  }
}
