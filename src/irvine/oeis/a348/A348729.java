package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A348729 Decimal expansion of the positive root of Shanks's simplest cubic associated with the prime p = 163.
 * @author Gregory Morse
 */
public class A348729 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A348729() {
    super(2, Polynomial.create(-1, -14, -11, 1), CR.valueOf(12), CR.valueOf(13));
  }
}
