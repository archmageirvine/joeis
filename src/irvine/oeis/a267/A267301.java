package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267301 Earliest positive increasing sequence having no 5-term subsequence with constant second differences.
 * @author Gregory Morse
 */
public class A267301 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267301() {
    super(1, 2, 5);
  }
}
