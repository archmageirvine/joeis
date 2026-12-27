package irvine.oeis.a333;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A333483 Sort all positive integers, first by sum of prime indices (A056239), then by number of prime indices (A001222).
 * @author Gregory Morse
 */
public class A333483 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A333483() {
    super(0, Order.HEINZ, 1, 1, p -> true);
  }
}
