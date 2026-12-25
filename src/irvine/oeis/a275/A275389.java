package irvine.oeis.a275;

import irvine.oeis.recur.BlockOrderPartitions;

/**
 * A275389 Number of set partitions of [n] with a strongly unimodal block size list.
 * @author Gregory Morse
 */
public class A275389 extends BlockOrderPartitions {

  /** Construct the sequence. */
  public A275389() {
    super(Order.UNIMODAL);
  }
}
