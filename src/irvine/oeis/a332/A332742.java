package irvine.oeis.a332;

import irvine.oeis.HeinzWords;

/**
 * A332742 Number of non-unimodal negated permutations of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A332742 extends HeinzWords {

  /** Construct the sequence. */
  public A332742() {
    super(p -> words(p).subtract(unimodal(p, true)));
  }
}
