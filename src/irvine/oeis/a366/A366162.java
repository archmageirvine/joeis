package irvine.oeis.a366;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A366162 Decimal expansion of the absolute value of the real part of the 4 complex roots of x^4 + x^2 + x + 1 = 0.
 * @author Gregory Morse
 */
public class A366162 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A366162() {
    super(0, Polynomial.create(-1, 0, -12, 0, 32, 0, 64), CR.valueOf(0.5), CR.valueOf(0.75));
  }
}
