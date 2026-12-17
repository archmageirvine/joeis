package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250274 Number of length n+1 0..5 arrays with the sum of the squares of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250274 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250274() {
    super(5, Score.SQUARE);
  }
}
