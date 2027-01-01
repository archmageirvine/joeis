package irvine.oeis.a111;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A111971 Decimal expansion of the height parameter of Graham's biggest little hexagon.
 * @author Gregory Morse
 */
public class A111971 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A111971() {
    super(0, Polynomial.create(-135, -720, -3160, 128, 13568, 1920, -14080, 2048, -3584, -4096, 8192), CR.valueOf(0.93896484375), CR.valueOf(0.939208984375));
  }
}
