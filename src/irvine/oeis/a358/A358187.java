package irvine.oeis.a358;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A358187 Decimal expansion of the positive real root r of x^4 + 2*x^3 - 1.
 * @author Gregory Morse
 */
public class A358187 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A358187() {
    super(0, Polynomial.create(-1, 0, 0, 2, 1),
      CR.valueOf(1).divide(CR.valueOf(2)), CR.valueOf(1));
  }
}
