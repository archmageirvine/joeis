package irvine.oeis.a100;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A100940 Continued fraction expansion of constant defined in A100939.
 * @author Gregory Morse
 */
public class A100940 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A100940() {
    super(0, new A100939().getCR());
  }
}
