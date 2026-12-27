package irvine.oeis.a347;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A347430 Simple continued fraction expansion of Pi^(3/2)/Gamma(3/4)^2.
 * @author Gregory Morse
 */
public class A347430 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A347430() {
    super(0, CR.PI.multiply(CR.PI.sqrt()).divide(CrFunctions.GAMMA.cr(CR.THREE.shiftRight(2)).square()));
  }
}
