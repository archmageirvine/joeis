package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250315 Number of length n+2 0..3 arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250315 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250315() {
    super(3, Score.SECOND_SQUARE);
  }
}
