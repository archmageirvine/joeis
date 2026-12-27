package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332328 Decimal expansion of the least positive zero of the 8th Maclaurin polynomial of cos x.
 * @author Gregory Morse
 */
public class A332328 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332328() {
    super(1, Polynomial.create(40320, 0, -20160, 0, 1680, 0, -56, 0, 1), CR.valueOf(1), CR.valueOf(2));
  }
}
