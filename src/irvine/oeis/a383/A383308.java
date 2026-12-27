package irvine.oeis.a383;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A383308 Number of integer partitions of n that can be partitioned into sets with a common sum.
 * @author Gregory Morse
 */
public class A383308 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A383308() {
    super(0, Rule.EQUAL_SUMS, Input.PARTS, true);
  }
}
