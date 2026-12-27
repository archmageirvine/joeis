package irvine.oeis.a333;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A333484 Sort all positive integers, first by sum of prime indices (A056239), then by decreasing number of prime indices (A001222).
 * @author Gregory Morse
 */
public class A333484 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A333484() {
    super(0, Order.HEINZ, -1, 1, p -> true);
  }
}
