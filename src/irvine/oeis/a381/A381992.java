package irvine.oeis.a381;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A381992 Number of integer partitions of n that can be partitioned into sets with distinct sums.
 * @author Gregory Morse
 */
public class A381992 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A381992() {
    super(0, Rule.DISTINCT_SUMS, Input.PARTS, true);
  }
}
