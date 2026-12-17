package irvine.oeis.a318;

import irvine.oeis.MultisetPartitions;

/**
 * A318362 Number of non-isomorphic set multipartitions (multisets of sets) of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318362 extends MultisetPartitions {

  /** Construct the sequence. */
  public A318362() {
    super(Part.SET, Weight.ORDINARY, true);
  }
}
