package irvine.oeis.a138;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A138731 Continued fraction for 6th Du Bois Reymond constant.
 * @author Gregory Morse
 */
public class A138731 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A138731() {
    super(0, new ZPolynomialFunction(Polynomial.create(-98, 3, -6, 1)).execute(CR.E.square()).divide(32));
  }
}
