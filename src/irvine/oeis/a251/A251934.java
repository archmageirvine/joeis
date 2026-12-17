package irvine.oeis.a251;

import irvine.oeis.SignedWindowSum;

/**
 * A251934 Number of length n+2 0..7 arrays with the sum of the maximum minus the median of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251934 extends SignedWindowSum {

  /** Construct the sequence. */
  public A251934() {
    super(7, Score.UPPER_GAP);
  }
}
