package irvine.oeis.a332;

import irvine.oeis.HeinzWords;

/**
 * A332672 Number of non-unimodal permutations of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A332672 extends HeinzWords {

  /** Construct the sequence. */
  public A332672() {
    super(p -> words(p).subtract(unimodal(p, false)));
  }
}
