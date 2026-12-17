package irvine.oeis.a323;

import irvine.oeis.HeinzWords;

/**
 * A323525 Number of ways to arrange the parts of a multiset whose multiplicities are the prime indices of n into a square matrix.
 * @author Gregory Morse
 */
public class A323525 extends HeinzWords {

  /** Construct the sequence. */
  public A323525() {
    super(HeinzWords::square);
  }
}
