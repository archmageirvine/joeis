package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A377849 Decimal expansion of the real root of x^3 + 2*x^2 - phi^2, where phi is the golden ratio (A001622).
 * @author Gregory Morse
 */
public class A377849 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A377849() {
    super(0, Polynomial.create(1, 0, -6, -3, 4, 4, 1),
      CR.valueOf(9).divide(CR.valueOf(10)), CR.valueOf(1));
  }
}
