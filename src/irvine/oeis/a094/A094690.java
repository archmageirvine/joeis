package irvine.oeis.a094;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A094690 Continued fraction expansion of (1+(1+(1+...)^(1/e))^(1/e))^(1/e).
 * @author Gregory Morse
 */
public class A094690 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A094690() {
    super(0, new A094689().getCR());
  }
}
