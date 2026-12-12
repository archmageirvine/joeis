package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A384278 Decimal expansion of the second smallest zero of the Laguerre polynomial of degree 3.
 * @author Gregory Morse
 */
public class A384278 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A384278() {
    super(1, Polynomial.create(-6, 18, -9, 1),
      CR.valueOf(2), CR.valueOf(3));
  }
}
