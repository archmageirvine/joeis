package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384280 Decimal expansion of the smallest zero of the Laguerre polynomial of degree 4.
 * @author Gregory Morse
 */
public class A384280 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384280() {
    super(0, Polynomial.create(24, -96, 72, -16, 1),
      CR.valueOf(1).divide(CR.valueOf(4)), CR.valueOf(1).divide(CR.valueOf(2)));
  }
}
