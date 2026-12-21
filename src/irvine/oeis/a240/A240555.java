package irvine.oeis.a240;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A240555 Lexicographically earliest positive increasing sequence such that no four terms have constant second differences.
 * @author Gregory Morse
 */
public class A240555 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A240555() {
    super(1, 2, 4);
  }
}
