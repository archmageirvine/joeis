package irvine.oeis.a382;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A382202 Number of normal multisets of size n that cannot be partitioned into a set of sets with distinct sums.
 * @author Gregory Morse
 */
public class A382202 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A382202() {
    super(0, Rule.DISTINCT_SUMS, Input.COMPOSITIONS, false);
  }
}
