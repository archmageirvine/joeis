package irvine.oeis.a240;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A240556 Earliest nonnegative increasing sequence with no 5-term subsequence of constant third differences.
 * @author Gregory Morse
 */
public class A240556 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A240556() {
    super(0, 3, 5);
  }
}
