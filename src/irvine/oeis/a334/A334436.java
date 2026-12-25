package irvine.oeis.a334;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A334436 Heinz numbers of all reversed integer partitions sorted first by sum and then reverse-lexicographically.
 * @author Gregory Morse
 */
public class A334436 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A334436() {
    super(0, Order.ASCENDING_PARTS, 0, -1, p -> true);
  }
}
