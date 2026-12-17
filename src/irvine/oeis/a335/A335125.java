package irvine.oeis.a335;

import irvine.oeis.HeinzWords;

/**
 * A335125 Number of anti-run permutations of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A335125 extends HeinzWords {

  /** Construct the sequence. */
  public A335125() {
    super(HeinzWords::separated);
  }
}
