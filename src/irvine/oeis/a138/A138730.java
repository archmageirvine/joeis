package irvine.oeis.a138;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A138730 Continued fraction for 4th Du Bois Reymond constant.
 * @author Gregory Morse
 */
public class A138730 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A138730() {
    super(0, new ZPolynomialFunction(Polynomial.create(-25, -4, 1)).execute(CR.E.square()).divide(8));
  }
}
