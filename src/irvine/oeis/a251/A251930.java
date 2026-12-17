package irvine.oeis.a251;

import irvine.oeis.SignedWindowSum;

/**
 * A251930 Number of length n+2 0..3 arrays with the sum of the maximum minus the median of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251930 extends SignedWindowSum {

  /** Construct the sequence. */
  public A251930() {
    super(3, Score.UPPER_GAP);
  }
}
