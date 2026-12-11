package irvine.oeis.a391;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A391410 Decimal expansion of the smallest positive root of P(x) = 2*x^4 + 36*x^3 - 22*x^2 - 6*x + 2.
 * @author Gregory Morse
 */
public class A391410 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A391410() {
    super(0, Polynomial.create(2, -6, -22, 36, 2),
      CR.valueOf(1).divide(CR.valueOf(5)), CR.valueOf(1).divide(CR.valueOf(4)));
  }
}
