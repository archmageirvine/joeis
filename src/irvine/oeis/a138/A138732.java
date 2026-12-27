package irvine.oeis.a138;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A138732 Continued fraction for 8th Du Bois Reymond constant.
 * @author Gregory Morse
 */
public class A138732 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A138732() {
    super(0, new ZPolynomialFunction(Polynomial.create(-1167, -8, 36, -24, 3)).execute(CR.E.square()).divide(384));
  }
}
