package irvine.oeis.a381;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A381994 Number of integer partitions of n that cannot be partitioned into sets with equal sums.
 * @author Gregory Morse
 */
public class A381994 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A381994() {
    super(0, Rule.EQUAL_SUMS, Input.PARTS, false);
  }
}
