package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250275 Number of length n+1 0..6 arrays with the sum of the squares of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250275 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250275() {
    super(6, Score.SQUARE);
  }
}
