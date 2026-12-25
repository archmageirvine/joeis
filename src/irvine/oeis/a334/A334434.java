package irvine.oeis.a334;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A334434 Heinz number of the n-th integer partition in graded lexicographic order.
 * @author Gregory Morse
 */
public class A334434 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A334434() {
    super(0, Order.DESCENDING_PARTS, 0, 1, p -> true);
  }
}
