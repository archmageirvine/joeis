package irvine.oeis.a381;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A381990 Number of integer partitions of n that cannot be partitioned into a set (or multiset) of sets with distinct sums.
 * @author Gregory Morse
 */
public class A381990 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A381990() {
    super(0, Rule.DISTINCT_SUMS, Input.PARTS, false);
  }
}
