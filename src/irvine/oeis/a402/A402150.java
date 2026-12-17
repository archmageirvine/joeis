package irvine.oeis.a402;

import irvine.oeis.HeinzWords;

/**
 * A402150 Number of 1-based restricted growth permutations of row n of A305936 (a multiset whose multiplicities are the prime indices of n).
 * @author Gregory Morse
 */
public class A402150 extends HeinzWords {

  /** Construct the sequence. */
  public A402150() {
    super(HeinzWords::restrictedGrowth);
  }
}
