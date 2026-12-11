package irvine.oeis.a335;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A335863 Decimal expansion of the negative of the zero x2 of the cubic polynomial x^3 - 2*x^2 - 10*x - 6.
 * @author Gregory Morse
 */
public class A335863 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A335863() {
    super(1, Polynomial.create(6, -10, 2, 1),
      CR.valueOf(3).divide(CR.valueOf(2)), CR.valueOf(2));
  }
}
