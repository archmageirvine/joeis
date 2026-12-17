package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250642 Number of length n+1 0..4 arrays with the sum of the maximum of each adjacent pair multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250642 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250642() {
    super(4, Score.MAX);
  }
}
