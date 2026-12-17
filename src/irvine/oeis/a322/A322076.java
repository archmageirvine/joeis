package irvine.oeis.a322;

import irvine.oeis.MultisetPartitions;

/**
 * A322076 Number of set multipartitions (multisets of sets) with no singletons, of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A322076 extends MultisetPartitions {

  /** Construct the sequence. */
  public A322076() {
    super(Part.NONSINGLETON, Weight.ORDINARY, false);
  }
}
