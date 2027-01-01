package irvine.oeis.a394;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A394817 Decimal expansion of the spherical cap radius for a spherical cap with 1/3rd of the volume of the unit sphere.
 * @author Gregory Morse
 */
public class A394817 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A394817() {
    super(0, Polynomial.create(-32, 0, 0, 0, 27, 0, 9), CR.valueOf(0.875), CR.ONE);
  }
}
