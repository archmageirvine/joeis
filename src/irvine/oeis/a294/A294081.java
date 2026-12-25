package irvine.oeis.a294;

import irvine.oeis.partition.TwoPowerPartitionSequence;

/**
 * A294081 Number of partitions of n into three squares and two nonnegative 7th powers.
 * @author Gregory Morse
 */
public class A294081 extends TwoPowerPartitionSequence {
  /** Construct the sequence. */
  public A294081() {
    super(2, 3, 7, 2);
  }
}
