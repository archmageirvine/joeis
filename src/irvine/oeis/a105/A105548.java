package irvine.oeis.a105;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A105548 Continued fraction expansion of prime nested radical A105546.
 * @author Gregory Morse
 */
public class A105548 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A105548() {
    super(0, new A105546().getCR());
  }
}
