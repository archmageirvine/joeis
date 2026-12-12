package irvine.oeis.a240;

import irvine.oeis.PartitionGapSequence;

/**
 * A240026 Number of partitions of n such that the successive differences of consecutive parts are nondecreasing.
 * @author Gregory Morse
 */
public class A240026 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A240026() {
    super(Order.NONINCREASING, false);
  }
}
