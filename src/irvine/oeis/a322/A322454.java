package irvine.oeis.a322;

import irvine.oeis.MultisetPartitions;

/**
 * A322454 Number of multiset partitions with no constant parts of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A322454 extends MultisetPartitions {

  /** Construct the sequence. */
  public A322454() {
    super(Part.MIXED, Weight.ORDINARY, false);
  }
}
