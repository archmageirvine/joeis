package irvine.oeis.a318;

import irvine.oeis.MultisetPartitions;

/**
 * A318360 Number of set multipartitions (multisets of sets) of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318360 extends MultisetPartitions {

  /** Construct the sequence. */
  public A318360() {
    super(Part.SET, Weight.ORDINARY, false);
  }
}
