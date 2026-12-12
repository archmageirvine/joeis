package irvine.oeis.a366;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A366185 Decimal expansion of the real root of the quintic equation x^5 + 3*x^4 + 4*x^3 + x -1 = 0.
 * @author Gregory Morse
 */
public class A366185 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A366185() {
    super(0, Polynomial.create(-1, 1, 0, 4, 3, 1),
      CR.valueOf(0), CR.valueOf(1));
  }
}
