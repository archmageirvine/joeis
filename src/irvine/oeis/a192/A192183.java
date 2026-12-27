package irvine.oeis.a192;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A192183 Continued fraction expansion of the largest real root of x^7-7x+3.
 * @author Gregory Morse
 */
public class A192183 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A192183() {
    super(0, new ZPolynomialFunction(Polynomial.create(3, -7, 0, 0, 0, 0, 0, 1)).inverseMonotone(CR.ONE, CR.TWO).execute(CR.ZERO));
  }
}
