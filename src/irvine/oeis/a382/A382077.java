package irvine.oeis.a382;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A382077 Number of integer partitions of n that can be partitioned into a set of sets.
 * @author Gregory Morse
 */
public class A382077 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A382077() {
    super(0, Rule.DISTINCT, Input.PARTS, true);
  }
}
