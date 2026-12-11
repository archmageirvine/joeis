package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384463 Decimal expansion of the weight factor for Laguerre-Gauss quadrature corresponding to abscissa A384277.
 * @author Gregory Morse
 */
public class A384463 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384463() {
    super(0, Polynomial.create(-4, 405, -1944, 1944),
      CR.valueOf(711093).divide(CR.valueOf(1000000)), CR.valueOf(355547).divide(CR.valueOf(500000)));
  }
}
