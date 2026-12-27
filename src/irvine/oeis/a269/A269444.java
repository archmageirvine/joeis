package irvine.oeis.a269;

import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A269444 Continued fraction expansion of the Dirichlet eta function at 3.
 * @author Gregory Morse
 */
public class A269444 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A269444() {
    super(0, CrFunctions.ZETA.cr(3).multiply(3).shiftRight(2));
  }
}
