package irvine.oeis.a321;

import irvine.oeis.MultisetPartitions;

/**
 * A321188 Number of set systems with no singletons whose multiset union is row n of A305936 (a multiset whose multiplicities are the prime indices of n).
 * @author Gregory Morse
 */
public class A321188 extends MultisetPartitions {

  /** Construct the sequence. */
  public A321188() {
    super(Part.NONSINGLETON, Weight.STRICT, false);
  }
}
