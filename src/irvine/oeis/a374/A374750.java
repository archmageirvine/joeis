package irvine.oeis.a374;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A374750 Decimal expansion of the second smallest univoque Pisot number.
 * @author Gregory Morse
 */
public class A374750 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A374750() {
    super(1, Polynomial.create(1, -1, 1, -1, 0, 0, 0, 0, 1, -2, 1, -2, 1), CR.valueOf(1.875), CR.TWO);
  }
}
