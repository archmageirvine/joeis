package irvine.oeis.a318;

import irvine.oeis.MultisetPartitions;

/**
 * A318285 Number of non-isomorphic multiset partitions of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318285 extends MultisetPartitions {

  /** Construct the sequence. */
  public A318285() {
    super(Part.ANY, Weight.ORDINARY, true);
  }
}
