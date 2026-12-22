package irvine.oeis.a266;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A266728 Stanley sequence S_5(0,3).
 * @author Gregory Morse
 */
public class A266728 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A266728() {
    super(0, 1, 5, 0, 3);
  }
}
