package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332323 Decimal expansion of the real zero (negated) of the 9th Maclaurin polynomial of e^x.
 * @author Gregory Morse
 */
public class A332323 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332323() {
    super(1, Polynomial.create(362880, -362880, 181440, -60480, 15120, -3024, 504, -72, 9, -1), CR.valueOf(3), CR.valueOf(4));
  }
}
