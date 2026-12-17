package irvine.oeis.a320;

import irvine.oeis.MultisetPartitions;

/**
 * A320659 Number of factorizations of A181821(n) into squarefree semiprimes. Number of multiset partitions, of a multiset whose multiplicities are the prime indices of n, into strict pairs.
 * @author Gregory Morse
 */
public class A320659 extends MultisetPartitions {

  /** Construct the sequence. */
  public A320659() {
    super(Part.EDGE, Weight.ORDINARY, false);
  }
}
