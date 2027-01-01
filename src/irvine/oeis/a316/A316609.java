package irvine.oeis.a316;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A316609 Decimal expansion of the ninth smallest known Salem number.
 * @author Gregory Morse
 */
public class A316609 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A316609() {
    super(1, Polynomial.create(1, 0, -1, -1, 0, 0, 0, 1, 1, 0, -1, -1, -1, 0, 1, 1, 0, 0, 0, -1, -1, 0, 1), CR.valueOf(1.1875), CR.valueOf(1.25));
  }
}
