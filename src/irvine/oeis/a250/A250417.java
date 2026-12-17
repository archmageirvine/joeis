package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250417 Number of length n+1 0..6 arrays with the sum of the minimum of each adjacent pair multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250417 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250417() {
    super(6, Score.MIN);
  }
}
