package irvine.oeis.a401;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A401294 Hexadecimal expansion of the tribonacci constant A058265.
 * @author Gregory Morse
 */
public class A401294 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A401294() {
    super(1, Polynomial.create(-1, -1, -1, 1), CR.valueOf(1.75), CR.valueOf(1.875), 16);
  }
}
