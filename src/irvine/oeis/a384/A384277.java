package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384277 Decimal expansion of the smallest zero of the Laguerre polynomial of degree 3.
 * @author Gregory Morse
 */
public class A384277 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384277() {
    super(0, Polynomial.create(-6, 18, -9, 1),
      CR.valueOf(0), CR.valueOf(1));
  }
}
