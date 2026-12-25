package irvine.oeis.a275;

import irvine.oeis.recur.BlockOrderPartitions;

/**
 * A275311 Number of set partitions of [n] with nondecreasing block sizes.
 * @author Gregory Morse
 */
public class A275311 extends BlockOrderPartitions {

  /** Construct the sequence. */
  public A275311() {
    super(Order.NONDECREASING);
  }
}
