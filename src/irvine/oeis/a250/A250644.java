package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250644 Number of length n+1 0..6 arrays with the sum of the maximum of each adjacent pair multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250644 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250644() {
    super(6, Score.MAX);
  }
}
