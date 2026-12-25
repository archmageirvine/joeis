package irvine.oeis.a100;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A100611 Continued fraction expansion of (Khinchin + (4+Khinchin*Khinchin)^(1/2))/2 [A100485], where Khinchin is Khinchin's constant (A002210).
 * @author Gregory Morse
 */
public class A100611 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A100611() {
    super(0, new A100485().getCR());
  }
}
