package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250314 Number of length n+2 0..2 arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250314 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250314() {
    super(2, Score.SECOND_SQUARE);
  }
}
