package irvine.oeis.a318;

import irvine.oeis.MultisetPartitions;

/**
 * A318286 Number of strict multiset partitions of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A318286 extends MultisetPartitions {

  /** Construct the sequence. */
  public A318286() {
    super(Part.ANY, Weight.STRICT, false);
  }
}
