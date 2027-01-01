package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A396707 Decimal expansion of a spherical cap height divided by sphere radius, the cap volume being 1/6 of the sphere volume.
 * @author Gregory Morse
 */
public class A396707 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A396707() {
    super(0, Polynomial.create(2, 0, -9, 3), CR.valueOf(0.5), CR.valueOf(0.625));
  }
}
