package irvine.oeis.a381;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A381996 Number of non-isomorphic multisets of size n that can be partitioned into a set of sets.
 * @author Gregory Morse
 */
public class A381996 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A381996() {
    super(0, Rule.DISTINCT, Input.MULTIPLICITIES, true);
  }
}
