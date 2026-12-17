package irvine.oeis.a318;

import irvine.oeis.HeinzWords;

/**
 * A318810 Number of necklace permutations of a multiset whose multiplicities are the prime indices of n &gt; 1.
 * @author Gregory Morse
 */
public class A318810 extends HeinzWords {

  /** Construct the sequence. */
  public A318810() {
    super(p -> necklaces(p, false));
  }
}
