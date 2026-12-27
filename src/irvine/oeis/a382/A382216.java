package irvine.oeis.a382;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A382216 Number of normal multisets of size n that can be partitioned into a set of sets with distinct sums.
 * @author Gregory Morse
 */
public class A382216 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A382216() {
    super(0, Rule.DISTINCT_SUMS, Input.COMPOSITIONS, true);
  }
}
