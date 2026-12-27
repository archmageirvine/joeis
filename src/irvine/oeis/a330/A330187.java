package irvine.oeis.a330;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A330187 Decimal expansion of the real zero (negated) of the 5th Maclaurin polynomial of e^x.
 * @author Gregory Morse
 */
public class A330187 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A330187() {
    super(1, Polynomial.create(120, -120, 60, -20, 5, -1), CR.valueOf(2), CR.valueOf(3));
  }
}
