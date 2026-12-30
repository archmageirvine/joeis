package irvine.oeis.a232;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A232327 A generalized Engel expansion of 1/Pi.
 * @author Gregory Morse
 */
public class A232327 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A232327() {
    super(CR.ONE.negate(), CR.PI.inverse());
  }
}
