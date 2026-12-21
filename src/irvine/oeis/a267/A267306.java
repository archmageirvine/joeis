package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267306 Earliest nonnegative increasing sequence having no 6-term subsequence with constant third differences.
 * @author Gregory Morse
 */
public class A267306 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267306() {
    super(0, 3, 6);
  }
}
