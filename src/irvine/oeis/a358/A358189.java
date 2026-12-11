package irvine.oeis.a358;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A358189 Decimal expansion of the positive real root r of x^4 + 2*x - 1.
 * @author Gregory Morse
 */
public class A358189 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A358189() {
    super(0, Polynomial.create(-1, 2, 0, 0, 1),
      CR.valueOf(0), CR.valueOf(1).divide(CR.valueOf(2)));
  }
}
