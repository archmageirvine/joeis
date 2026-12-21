package irvine.oeis.a267;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A267650 Stanley sequence S_4(0,3): lexicographic first increasing sequence with a(0) = 0, a(1) = 3 and no 4 terms in arithmetic progression.
 * @author Gregory Morse
 */
public class A267650 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A267650() {
    super(0, 1, 4, 0, 3);
  }
}
