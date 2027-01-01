package irvine.oeis.a173;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A173685 Decimal expansion of negative of previously unknown transition arising in exact dynamics for fully connected nonlinear network.
 * @author Gregory Morse
 */
public class A173685 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A173685() {
    super(1, Polynomial.create(108, 43, 2, -2), CR.SIX, CR.valueOf(6.125));
  }
}
