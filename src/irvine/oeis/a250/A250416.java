package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250416 Number of length n+1 0..5 arrays with the sum of the minimum of each adjacent pair multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250416 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250416() {
    super(5, Score.MIN);
  }
}
