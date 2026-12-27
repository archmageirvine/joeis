package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A336198 Decimal expansion of the radius of a sphere centered on the surface of a unit-radius sphere and dividing it into two parts of equal volume.
 * @author Gregory Morse
 */
public class A336198 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A336198() {
    super(1, Polynomial.create(8, 0, 0, -8, 3), CR.ONE, CR.TWO);
  }
}
