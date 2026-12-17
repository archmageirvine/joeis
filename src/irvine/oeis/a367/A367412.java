package irvine.oeis.a367;

import irvine.oeis.PartitionStatisticRows;

/**
 * A367412 Triangle read by rows with all zeros removed where T(n,k) is the number of integer partitions of n with k different semi-sums.
 * @author Gregory Morse
 */
public class A367412 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A367412() {
    super(0, 1, true, PartitionStatisticRows::pairCount);
  }
}
