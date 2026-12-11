package irvine.oeis.a238;

import irvine.oeis.PartitionGapSequence;

/**
 * A238424 Number of partitions of n without three consecutive parts in arithmetic progression.
 * @author Gregory Morse
 */
public class A238424 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A238424() {
    super(Order.UNEQUAL, false);
  }
}
