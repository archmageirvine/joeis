package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A195600 Continued fraction for beta = 3/(2*log(alpha/2)); alpha = A195596.
 * @author Gregory Morse
 */
public class A195600 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A195600() {
    super(0, CR.THREE.divide(new A195596().getCR().shiftRight(1).log().multiply(2)));
  }
}
