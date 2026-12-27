package irvine.oeis.a292;

import irvine.oeis.partition.PartitionIntoSets;

/**
 * A292444 Number of non-isomorphic finite multisets that cannot be expressed as the multiset-union of a set of sets.
 * @author Gregory Morse
 */
public class A292444 extends PartitionIntoSets {

  /** Construct the sequence. */
  public A292444() {
    super(1, Rule.DISTINCT, Input.MULTIPLICITIES, false);
  }
}
