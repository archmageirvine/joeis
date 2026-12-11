package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384464 Decimal expansion of the weight factor for Laguerre-Gauss quadrature corresponding to abscissa A384278.
 * @author Gregory Morse
 */
public class A384464 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384464() {
    super(0, Polynomial.create(-4, 405, -1944, 1944),
      CR.valueOf(278517).divide(CR.valueOf(1000000)), CR.valueOf(139259).divide(CR.valueOf(500000)));
  }
}
