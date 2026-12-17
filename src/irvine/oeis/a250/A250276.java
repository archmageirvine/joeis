package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250276 Number of length n+1 0..7 arrays with the sum of the squares of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250276 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250276() {
    super(7, Score.SQUARE);
  }
}
