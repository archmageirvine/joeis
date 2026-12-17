package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250415 Number of length n+1 0..4 arrays with the sum of the minimum of each adjacent pair multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250415 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250415() {
    super(4, Score.MIN);
  }
}
