package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384467 Decimal expansion of the weight factor for Laguerre-Gauss quadrature corresponding to abscissa A384281.
 * @author Gregory Morse
 */
public class A384467 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384467() {
    super(0, Polynomial.create(9, -16960, 504576, -1990656, 1990656),
      CR.valueOf(178709).divide(CR.valueOf(500000)), CR.valueOf(357419).divide(CR.valueOf(1000000)));
  }
}
