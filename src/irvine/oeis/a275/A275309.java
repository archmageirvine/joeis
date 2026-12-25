package irvine.oeis.a275;

import irvine.oeis.recur.BlockOrderPartitions;

/**
 * A275309 Number of set partitions of [n] with decreasing block sizes.
 * @author Gregory Morse
 */
public class A275309 extends BlockOrderPartitions {

  /** Construct the sequence. */
  public A275309() {
    super(Order.DECREASING);
  }
}
