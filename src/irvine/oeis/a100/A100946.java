package irvine.oeis.a100;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A100946 Continued fraction of nested surd in A100945.
 * @author Gregory Morse
 */
public class A100946 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A100946() {
    super(0, new A100945().getCR());
  }
}
