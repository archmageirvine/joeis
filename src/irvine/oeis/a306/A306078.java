package irvine.oeis.a306;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A306078 Decimal expansion of the third smallest known Salem number.
 * @author Gregory Morse
 */
public class A306078 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A306078() {
    super(1, Polynomial.create(1, 0, 0, -1, -1, 0, 0, 1, 0, 0, -1, -1, 0, 0, 1), CR.valueOf(1.125), CR.valueOf(1.25));
  }
}
