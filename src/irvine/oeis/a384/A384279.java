package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384279 Decimal expansion of the largest zero of the Laguerre polynomial of degree 3.
 * @author Gregory Morse
 */
public class A384279 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384279() {
    super(1, Polynomial.create(-6, 18, -9, 1),
      CR.valueOf(6), CR.valueOf(7));
  }
}
