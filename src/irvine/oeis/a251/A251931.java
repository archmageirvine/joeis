package irvine.oeis.a251;

import irvine.oeis.SignedWindowSum;

/**
 * A251931 Number of length n+2 0..4 arrays with the sum of the maximum minus the median of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251931 extends SignedWindowSum {

  /** Construct the sequence. */
  public A251931() {
    super(4, Score.UPPER_GAP);
  }
}
