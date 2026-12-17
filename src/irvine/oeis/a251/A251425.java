package irvine.oeis.a251;

import irvine.oeis.SignedWindowSum;

/**
 * A251425 Number of length n+2 0..5 arrays with the sum of the maximum minus twice the median plus the minimum of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251425 extends SignedWindowSum {

  /** Construct the sequence. */
  public A251425() {
    super(5, Score.DEVIATION);
  }
}
