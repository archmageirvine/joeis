package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384586 Decimal expansion of the second largest zero of the Laguerre polynomial of degree 4.
 * @author Gregory Morse
 */
public class A384586 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384586() {
    super(1, Polynomial.create(24, -96, 72, -16, 1),
      CR.valueOf(4), CR.valueOf(5));
  }
}
