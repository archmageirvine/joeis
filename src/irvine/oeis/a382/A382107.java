package irvine.oeis.a382;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A382107 Decimal expansion of the weight factor for Legendre-Gauss quadrature corresponding to abscissa A372271.
 * @author Gregory Morse
 */
public class A382107 extends PolynomialRootExpansionSequence {

  protected A382107(final CR lo, final CR hi) {
    // Eliminate the nonzero root x of P6 from 49 w P7(x)^2 = 2(1-x^2).
    super(0, Polynomial.create(-58564, 629325, -2025000, 2025000), lo, hi);
  }

  /** Construct the sequence. */
  public A382107() {
    this(CR.valueOf(0.375), CR.valueOf(0.5));
  }
}
