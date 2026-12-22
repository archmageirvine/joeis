package irvine.oeis.a240;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A240557 Earliest positive increasing sequence with no 5-term subsequence of constant third differences.
 * @author Gregory Morse
 */
public class A240557 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A240557() {
    super(1, 3, 5);
  }
}
