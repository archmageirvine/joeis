package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332324 Decimal expansion of the minimum value of the 4th Maclaurin polynomial of e^x.
 * @author Gregory Morse
 */
public class A332324 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332324() {
    // Eliminate x between 6 + 6*x + 3*x^2 + x^3 = 0 and 24*y = x^4.
    super(0, Polynomial.create(3, -12, 12, -32), CR.valueOf(0), CR.valueOf(1));
  }
}
