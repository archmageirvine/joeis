package irvine.oeis.a334;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A334438 Heinz numbers of all integer partitions sorted first by sum, then by length, and finally reverse-lexicographically.
 * @author Gregory Morse
 */
public class A334438 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A334438() {
    super(0, Order.DESCENDING_PARTS, 1, -1, p -> true);
  }
}
