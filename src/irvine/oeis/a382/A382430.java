package irvine.oeis.a382;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A382430 Number of non-isomorphic finite multisets of size n that cannot be partitioned into sets with distinct sums.
 * @author Gregory Morse
 */
public class A382430 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A382430() {
    super(0, Rule.DISTINCT_SUMS, Input.MULTIPLICITIES, false);
  }
}
