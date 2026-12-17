package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250273 Number of length n+1 0..4 arrays with the sum of the squares of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250273 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250273() {
    super(4, Score.SQUARE);
  }
}
