package irvine.oeis.a401;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A401292 Hexadecimal expansion of the supergolden ratio A092526.
 * @author Gregory Morse
 */
public class A401292 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A401292() {
    super(1, Polynomial.create(-1, 0, -1, 1), CR.valueOf(1.375), CR.valueOf(1.5), 16);
  }
}
