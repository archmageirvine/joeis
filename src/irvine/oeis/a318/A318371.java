package irvine.oeis.a318;

import irvine.oeis.MultisetPartitions;

/**
 * A318371 Number of non-isomorphic strict set multipartitions (sets of sets) of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318371 extends MultisetPartitions {

  /** Construct the sequence. */
  public A318371() {
    super(Part.SET, Weight.STRICT, true);
  }
}
