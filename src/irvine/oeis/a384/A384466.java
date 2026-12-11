package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384466 Decimal expansion of the weight factor for Laguerre-Gauss quadrature corresponding to abscissa A384280.
 * @author Gregory Morse
 */
public class A384466 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384466() {
    super(0, Polynomial.create(9, -16960, 504576, -1990656, 1990656),
      CR.valueOf(9).divide(CR.valueOf(16)), CR.valueOf(5).divide(CR.valueOf(8)));
  }
}
