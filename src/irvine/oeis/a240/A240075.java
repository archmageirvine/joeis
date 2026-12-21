package irvine.oeis.a240;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A240075 Lexicographically earliest nonnegative increasing sequence such that no four terms have constant second differences.
 * @author Gregory Morse
 */
public class A240075 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A240075() {
    super(0, 2, 4);
  }
}
