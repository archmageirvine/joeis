package irvine.oeis.a275;

import irvine.oeis.recur.BlockOrderPartitions;

/**
 * A275312 Number of set partitions of [n] with increasing block sizes.
 * @author Gregory Morse
 */
public class A275312 extends BlockOrderPartitions {

  /** Construct the sequence. */
  public A275312() {
    super(Order.INCREASING);
  }
}
