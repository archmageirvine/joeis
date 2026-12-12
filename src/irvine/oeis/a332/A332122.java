package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A332122 Decimal expansion of unique real root of the polynomial X^3 - X^2 - X/2 - 1/6.
 * @author Gregory Morse
 */
public class A332122 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A332122() {
    super(1, Polynomial.create(-1, -3, -6, 6),
      CR.valueOf(1), CR.valueOf(2));
  }
}
