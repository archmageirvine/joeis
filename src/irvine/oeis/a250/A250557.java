package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250557 Number of length n+2 0..4 arrays with the sum of second differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250557 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250557() {
    super(4, Score.SECOND);
  }
}
