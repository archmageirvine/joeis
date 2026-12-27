package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332329 Decimal expansion of the next-to-least positive zero of the 4th Maclaurin polynomial of cos x.
 * @author Gregory Morse
 */
public class A332329 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332329() {
    super(1, Polynomial.create(24, 0, -12, 0, 1), CR.valueOf(3), CR.valueOf(4));
  }
}
