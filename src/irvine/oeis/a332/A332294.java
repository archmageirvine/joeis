package irvine.oeis.a332;

import irvine.oeis.HeinzWords;

/**
 * A332294 Number of unimodal permutations of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A332294 extends HeinzWords {

  /** Construct the sequence. */
  public A332294() {
    super(p -> unimodal(p, false));
  }
}
