package irvine.oeis.a320;

import irvine.oeis.MultisetPartitions;

/**
 * A320658 Number of factorizations of A181821(n) into semiprimes. Number of multiset partitions, of a multiset whose multiplicities are the prime indices of n, into pairs.
 * @author Gregory Morse
 */
public class A320658 extends MultisetPartitions {

  /** Construct the sequence. */
  public A320658() {
    super(Part.PAIR, Weight.ORDINARY, false);
  }
}
