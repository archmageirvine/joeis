package irvine.oeis.a374;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A374751 Decimal expansion of the third smallest univoque Pisot number.
 * @author Gregory Morse
 */
public class A374751 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A374751() {
    super(1, Polynomial.create(1, 0, -2, -1, 1), CR.valueOf(1.875), CR.TWO);
  }
}
