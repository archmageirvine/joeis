package irvine.oeis.a240;

import irvine.oeis.PartitionGapSequence;

/**
 * A240027 Number of partitions of n such that the successive differences of consecutive parts are strictly increasing.
 * @author Gregory Morse
 */
public class A240027 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A240027() {
    super(Order.DECREASING, false);
  }
}
