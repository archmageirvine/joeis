package irvine.oeis.a333;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A333485 Heinz numbers of all integer partitions sorted first by sum, then by decreasing length, and finally lexicographically. A code for the Fenner-Loizou tree A228100.
 * @author Gregory Morse
 */
public class A333485 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A333485() {
    super(0, Order.DESCENDING_PARTS, -1, 1, p -> true);
  }
}
