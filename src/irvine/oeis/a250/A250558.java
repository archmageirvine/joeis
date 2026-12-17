package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250558 Number of length n+2 0..5 arrays with the sum of second differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250558 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250558() {
    super(5, Score.SECOND);
  }
}
