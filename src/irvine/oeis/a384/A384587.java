package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384587 Decimal expansion of the largest zero of the Laguerre polynomial of degree 4.
 * @author Gregory Morse
 */
public class A384587 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384587() {
    super(1, Polynomial.create(24, -96, 72, -16, 1),
      CR.valueOf(9), CR.valueOf(10));
  }
}
