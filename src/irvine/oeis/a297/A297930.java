package irvine.oeis.a297;

import irvine.oeis.partition.TwoPowerPartitionSequence;

/**
 * A297930 Number of partitions of n into 2 squares and 2 nonnegative cubes.
 * @author Gregory Morse
 */
public class A297930 extends TwoPowerPartitionSequence {
  /** Construct the sequence. */
  public A297930() {
    super(2, 2, 3, 2);
  }
}
