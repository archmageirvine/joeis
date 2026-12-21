package irvine.oeis.a382;

import irvine.oeis.HeinzWords;

/**
 * A382773 Number of ways to permute a multiset whose multiplicities are the prime indices of n so that the run-lengths are all different.
 * @author Gregory Morse
 */
public class A382773 extends HeinzWords {

  /** Construct the sequence. */
  public A382773() {
    super(A382771::distinct);
  }
}
