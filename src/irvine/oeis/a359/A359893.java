package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticRows;

/**
 * A359893 Triangle read by rows where T(n,k) is the number of integer partitions of n with median k, where k ranges from 1 to n in steps of 1/2.
 * @author Gregory Morse
 */
public class A359893 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A359893() {
    super(1, 1, false, PartitionStatisticRows::medianIndex);
  }
}
