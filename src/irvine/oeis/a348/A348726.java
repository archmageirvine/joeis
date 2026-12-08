package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A348726 Decimal expansion of the positive root of Shanks' simplest cubic associated with the prime p = 37.
 * @author Gregory Morse
 */
public class A348726 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A348726() {
    super(1, Polynomial.create(-1, -7, -4, 1), CR.valueOf(5), CR.valueOf(6));
  }
}
