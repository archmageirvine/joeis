package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267307 Earliest positive increasing sequence having no 6-term subsequence with constant third differences.
 * @author Gregory Morse
 */
public class A267307 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267307() {
    super(1, 3, 6);
  }
}
