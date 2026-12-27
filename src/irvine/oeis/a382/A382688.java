package irvine.oeis.a382;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A382688 Decimal expansion of the weight factor for Legendre-Gauss quadrature corresponding to abscissa A372274.
 * @author Gregory Morse
 */
public class A382688 extends PolynomialRootExpansionSequence {

  protected A382688(final CR lo, final CR hi) {
    // Eliminate the nonzero root x of P7 from 64 w P8(x)^2 = 2(1-x^2).
    super(0, Polynomial.create(-1976763932, 27510743799L, -113071253400L, 142943535000L), lo, hi);
  }

  /** Construct the sequence. */
  public A382688() {
    this(CR.valueOf(0.375), CR.valueOf(0.5));
  }
}
