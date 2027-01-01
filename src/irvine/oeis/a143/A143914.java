package irvine.oeis.a143;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.CertifiedConvergentSequence;

/**
 * A143914 Numerators of continued fraction convergents to e^(W(e-1)/(e-1)) where W(z) denotes the Lambert W function and e = 2.718281828...
 * @author Gregory Morse
 */
public class A143914 extends CertifiedConvergentSequence {

  protected A143914(final boolean numerator) {
    super(0, LambertW.principal(CR.E.subtract(CR.ONE)).divide(CR.E.subtract(CR.ONE)).exp(), numerator);
  }

  /** Construct the sequence. */
  public A143914() {
    this(true);
  }
}
