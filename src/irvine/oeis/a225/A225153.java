package irvine.oeis.a225;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A225153 Continued fraction for the positive root of x^x^x^x = 2 (A225134).
 * @author Gregory Morse
 */
public class A225153 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A225153() {
    super(0, new A225134().getCR());
  }
}
