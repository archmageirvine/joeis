package irvine.oeis.a251;

import irvine.oeis.SignedWindowSum;

/**
 * A251933 Number of length n+2 0..6 arrays with the sum of the maximum minus the median of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251933 extends SignedWindowSum {

  /** Construct the sequence. */
  public A251933() {
    super(6, Score.UPPER_GAP);
  }
}
