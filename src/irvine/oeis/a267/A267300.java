package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267300 Earliest nonnegative increasing sequence having no 5-term subsequence with constant second differences.
 * @author Gregory Morse
 */
public class A267300 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267300() {
    super(0, 2, 5);
  }
}
