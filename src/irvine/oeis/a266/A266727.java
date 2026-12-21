package irvine.oeis.a266;

import irvine.oeis.recur.PolynomialAvoidanceSequence;

/**
 * A266727 Stanley sequence S(0,1,7).
 * @author Gregory Morse
 */
public class A266727 extends PolynomialAvoidanceSequence {

  /** Construct the sequence. */
  public A266727() {
    super(0, 1, 3, 0, 1, 7);
  }
}
