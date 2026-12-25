package irvine.oeis.a334;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A334433 Heinz numbers of all integer partitions sorted first by sum, then by length, and finally lexicographically.
 * @author Gregory Morse
 */
public class A334433 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A334433() {
    super(0, Order.DESCENDING_PARTS, 1, 1, p -> true);
  }
}
