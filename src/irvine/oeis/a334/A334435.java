package irvine.oeis.a334;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A334435 Heinz numbers of all reversed integer partitions sorted first by sum, then by length, and finally reverse-lexicographically.
 * @author Gregory Morse
 */
public class A334435 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A334435() {
    super(0, Order.ASCENDING_PARTS, 1, -1, p -> true);
  }
}
