package irvine.oeis.a382;

import irvine.oeis.HeinzWords;

/**
 * A382858 Number of ways to permute a multiset whose multiplicities are the prime indices of n so that the run-lengths are all equal.
 * @author Gregory Morse
 */
public class A382858 extends HeinzWords {

  /** Construct the sequence. */
  public A382858() {
    super(HeinzWords::equalRuns);
  }
}
