package irvine.oeis.a367;

import irvine.oeis.PartitionSumRows;

/**
 * A367404 Triangle read by rows where T(n,k) is the number of integer partitions of n with a semi-sum k.
 * @author Gregory Morse
 */
public class A367404 extends PartitionSumRows {

  /** Construct the sequence. */
  public A367404() {
    super(2, 2, false, false, PartitionSumRows::pairs);
  }
}
