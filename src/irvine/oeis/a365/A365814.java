package irvine.oeis.a365;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A365814 Decimal expansion of the largest root of the polynomial x^3 - 2*x^2 - 2*x + 2.
 * @author Gregory Morse
 */
public class A365814 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A365814() {
    super(1, Polynomial.create(2, -2, -2, 1),
      CR.valueOf(2), CR.valueOf(3));
  }
}
