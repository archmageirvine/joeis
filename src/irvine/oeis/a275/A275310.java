package irvine.oeis.a275;

import irvine.oeis.recur.BlockOrderPartitions;

/**
 * A275310 Number of set partitions of [n] with nonincreasing block sizes.
 * @author Gregory Morse
 */
public class A275310 extends BlockOrderPartitions {

  /** Construct the sequence. */
  public A275310() {
    super(Order.NONINCREASING);
  }
}
