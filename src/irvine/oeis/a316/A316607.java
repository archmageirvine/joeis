package irvine.oeis.a316;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A316607 Decimal expansion of the seventh smallest known Salem number.
 * @author Gregory Morse
 */
public class A316607 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A316607() {
    super(1, Polynomial.create(1, 0, 0, -1, 0, -1, 0, -1, 0, 0, 1), CR.valueOf(1.125), CR.valueOf(1.25));
  }
}
