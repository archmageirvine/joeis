package irvine.oeis.a334;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A334437 Heinz number of the n-th reversed integer partition in graded lexicographical order.
 * @author Gregory Morse
 */
public class A334437 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A334437() {
    super(0, Order.ASCENDING_PARTS, 0, 1, p -> true);
  }
}
