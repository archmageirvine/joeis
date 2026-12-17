package irvine.oeis.a402;

import irvine.oeis.HeinzWords;

/**
 * A402149 Number of non-1-based restricted growth permutations of row n of A305936 (a multiset whose multiplicities are the prime indices of n).
 * @author Gregory Morse
 */
public class A402149 extends HeinzWords {

  /** Construct the sequence. */
  public A402149() {
    super(p -> words(p).subtract(restrictedGrowth(p)));
  }
}
