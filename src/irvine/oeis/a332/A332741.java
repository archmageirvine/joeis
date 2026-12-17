package irvine.oeis.a332;

import irvine.oeis.HeinzWords;

/**
 * A332741 Number of unimodal negated permutations of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A332741 extends HeinzWords {

  /** Construct the sequence. */
  public A332741() {
    super(p -> unimodal(p, true));
  }
}
