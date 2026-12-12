package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384281 Decimal expansion of the second smallest zero of the Laguerre polynomial of degree 4.
 * @author Gregory Morse
 */
public class A384281 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384281() {
    super(1, Polynomial.create(24, -96, 72, -16, 1),
      CR.valueOf(1), CR.valueOf(2));
  }
}
