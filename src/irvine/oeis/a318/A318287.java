package irvine.oeis.a318;

import irvine.oeis.MultisetPartitions;

/**
 * A318287 Number of non-isomorphic strict multiset partitions of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318287 extends MultisetPartitions {

  /** Construct the sequence. */
  public A318287() {
    super(Part.ANY, Weight.STRICT, true);
  }
}
