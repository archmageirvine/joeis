package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332331 Decimal expansion of the next-to-least positive zero of the 12th Maclaurin polynomial of cos x.
 * @author Gregory Morse
 */
public class A332331 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332331() {
    super(1, Polynomial.create(479001600, 0, -239500800, 0, 19958400, 0, -665280, 0, 11880, 0, -132, 0, 1), CR.valueOf(4), CR.valueOf(5));
  }
}
