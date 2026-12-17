package irvine.oeis.a251;

import irvine.oeis.SignedWindowSum;

/**
 * A251932 Number of length n+2 0..5 arrays with the sum of the maximum minus the median of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251932 extends SignedWindowSum {

  /** Construct the sequence. */
  public A251932() {
    super(5, Score.UPPER_GAP);
  }
}
