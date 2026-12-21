package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267305 Earliest positive increasing sequence having no 7-term subsequence with constant second differences.
 * @author Gregory Morse
 */
public class A267305 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267305() {
    super(1, 2, 7);
  }
}
