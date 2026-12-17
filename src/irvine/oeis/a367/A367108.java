package irvine.oeis.a367;

import irvine.oeis.PartitionSumRows;

/**
 * A367108 Triangle read by rows where T(n,k) is the number of integer partitions of n with a unique submultiset summing to k.
 * @author Gregory Morse
 */
public class A367108 extends PartitionSumRows {

  /** Construct the sequence. */
  public A367108() {
    super(1, 0, false, false, PartitionSumRows::unique);
  }
}
