package irvine.oeis.a316;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A316389 Continued fraction expansion of largest root of x^3 - 7*x + 7.
 * @author Gregory Morse
 */
public class A316389 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A316389() {
    super(0, new ZPolynomialFunction(Polynomial.create(7, -7, 0, 1)).inverseMonotone(CR.THREE.shiftRight(1), CR.TWO).execute(CR.ZERO));
  }
}
