package irvine.oeis.a382;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A382078 Number of integer partitions of n that cannot be partitioned into a set of sets.
 * @author Gregory Morse
 */
public class A382078 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A382078() {
    super(0, Rule.DISTINCT, Input.PARTS, false);
  }
}
