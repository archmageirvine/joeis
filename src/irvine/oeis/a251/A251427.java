package irvine.oeis.a251;

import irvine.oeis.SignedWindowSum;

/**
 * A251427 Number of length n+2 0..7 arrays with the sum of the maximum minus twice the median plus the minimum of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251427 extends SignedWindowSum {

  /** Construct the sequence. */
  public A251427() {
    super(7, Score.DEVIATION);
  }
}
