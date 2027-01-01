package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A398938 Decimal expansion of the volume of a canonical (dual-uniform) 10-gonal trapezohedron with unit short edge length.
 * @author Gregory Morse
 */
public class A398938 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A398938() {
    super(3, Polynomial.create(390625, 0, -156375000, 0, 3846436875L, 0, -163806300, 0, 6561), CR.valueOf(157.875), CR.valueOf(158.0));
  }
}
