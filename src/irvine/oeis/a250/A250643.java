package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum;

/**
 * A250643 Number of length n+1 0..5 arrays with the sum of the maximum of each adjacent pair multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250643 extends SignedWindowSum {

  /** Construct the sequence. */
  public A250643() {
    super(5, Score.MAX);
  }
}
