package irvine.oeis.a077;

import irvine.oeis.a370.A370746;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A077387 Continued fraction expansion of Product_{p prime} (1 + p/((p-1)^2*(p+1))).
 * @author Gregory Morse
 */
public class A077387 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A077387() {
    super(0, new A370746().getCR().multiply(5).divide(4));
  }
}
