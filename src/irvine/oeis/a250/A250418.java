package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250418 Number of length n+1 0..7 arrays with the sum of the minimum of each adjacent pair multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250418 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250418() {
    super(7, Score.MIN);
  }
}
