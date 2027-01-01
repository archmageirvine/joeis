package irvine.oeis.a111;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A111970 Decimal expansion of the width parameter of Graham's biggest little hexagon.
 * @author Gregory Morse
 */
public class A111970 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A111970() {
    super(0, Polynomial.create(-351, 1440, 2520, -12672, -8192, 38528, 18176, -44032, -19968, 16384, 8192), CR.valueOf(0.34375), CR.valueOf(0.375));
  }
}
