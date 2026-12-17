package irvine.oeis.a318;

import irvine.oeis.HeinzWords;

/**
 * A318808 Number of Lyndon permutations of a multiset whose multiplicities are the prime indices of n &gt; 1.
 * @author Gregory Morse
 */
public class A318808 extends HeinzWords {

  /** Construct the sequence. */
  public A318808() {
    super(p -> necklaces(p, true));
  }
}
