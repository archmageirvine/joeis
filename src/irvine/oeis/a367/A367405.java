package irvine.oeis.a367;

import irvine.oeis.PartitionSumRows;

/**
 * A367405 Triangle read by rows where T(n,k) is the number of strict integer partitions of n with two distinct parts summing to k.
 * @author Gregory Morse
 */
public class A367405 extends PartitionSumRows {

  /** Construct the sequence. */
  public A367405() {
    super(3, 3, true, false, PartitionSumRows::pairs);
  }
}
