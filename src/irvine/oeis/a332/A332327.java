package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332327 Decimal expansion of the least positive zero of the 6th Maclaurin polynomial of cos x.
 * @author Gregory Morse
 */
public class A332327 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332327() {
    super(1, Polynomial.create(720, 0, -360, 0, 30, 0, -1), CR.valueOf(1), CR.valueOf(2));
  }
}
