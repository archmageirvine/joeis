package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267302 Earliest nonnegative increasing sequence having no 6-term subsequence with constant second differences.
 * @author Gregory Morse
 */
public class A267302 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267302() {
    super(0, 2, 6);
  }
}
