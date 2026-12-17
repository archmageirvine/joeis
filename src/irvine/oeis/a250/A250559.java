package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250559 Number of length n+2 0..6 arrays with the sum of second differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250559 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250559() {
    super(6, Score.SECOND);
  }
}
