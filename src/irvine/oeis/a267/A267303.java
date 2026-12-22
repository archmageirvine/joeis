package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267303 Earliest positive increasing sequence having no 6-term subsequence with constant second differences.
 * @author Gregory Morse
 */
public class A267303 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267303() {
    super(1, 2, 6);
  }
}
