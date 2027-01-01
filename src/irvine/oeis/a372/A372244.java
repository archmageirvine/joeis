package irvine.oeis.a372;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A372244 Decimal expansion of the maverick constant lambda^*.
 * @author Gregory Morse
 */
public class A372244 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A372244() {
    super(1, Polynomial.create(-1, 0, 4, 0, -5, 0, 1), CR.TWO, CR.valueOf(2.125));
  }
}
