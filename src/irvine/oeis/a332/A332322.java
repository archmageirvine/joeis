package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332322 Decimal expansion of the real zero (negated) of the 7th Maclaurin polynomial of e^x.
 * @author Gregory Morse
 */
public class A332322 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332322() {
    super(1, Polynomial.create(5040, -5040, 2520, -840, 210, -42, 7, -1), CR.valueOf(2), CR.valueOf(3));
  }
}
