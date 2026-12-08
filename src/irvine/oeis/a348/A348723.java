package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A348723 Decimal expansion of the positive root of Shanks' simplest cubic associated with the prime p = 19.
 * @author Gregory Morse
 */
public class A348723 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A348723() {
    super(1, Polynomial.create(-1, -5, -2, 1), CR.valueOf(3), CR.valueOf(4));
  }
}
