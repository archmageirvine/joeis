package irvine.oeis.a292;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A292432 Number of normal multisets that cannot be expressed as the multiset-union of a set of sets.
 * @author Gregory Morse
 */
public class A292432 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A292432() {
    super(1, Rule.DISTINCT, Input.COMPOSITIONS, false);
  }
}
