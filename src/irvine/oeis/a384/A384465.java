package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384465 Decimal expansion of the weight factor for Laguerre-Gauss quadrature corresponding to abscissa A384279.
 * @author Gregory Morse
 */
public class A384465 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384465() {
    super(-1, Polynomial.create(-4, 405, -1944, 1944),
      CR.valueOf(10389).divide(CR.valueOf(1000000)), CR.valueOf(1039).divide(CR.valueOf(100000)));
  }
}
