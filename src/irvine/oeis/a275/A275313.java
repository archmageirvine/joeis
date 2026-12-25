package irvine.oeis.a275;

import irvine.oeis.recur.BlockOrderPartitions;

/**
 * A275313 Number of set partitions of [n] where adjacent blocks differ in size.
 * @author Gregory Morse
 */
public class A275313 extends BlockOrderPartitions {

  /** Construct the sequence. */
  public A275313() {
    super(Order.ADJACENT_DISTINCT);
  }
}
