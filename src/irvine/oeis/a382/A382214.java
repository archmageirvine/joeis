package irvine.oeis.a382;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A382214 Number of normal multisets of size n that can be partitioned into a set of sets.
 * @author Gregory Morse
 */
public class A382214 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A382214() {
    super(0, Rule.DISTINCT, Input.COMPOSITIONS, true);
  }
}
