package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267304 Earliest nonnegative increasing sequence having no 7-term subsequence with constant second differences.
 * @author Gregory Morse
 */
public class A267304 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267304() {
    super(0, 2, 7);
  }
}
