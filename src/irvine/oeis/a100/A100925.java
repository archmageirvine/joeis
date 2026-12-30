package irvine.oeis.a100;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A100925 Continued fraction expansion of constant defined in A100924.
 * @author Gregory Morse
 */
public class A100925 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A100925() {
    super(0, new A100924().getCR());
  }
}
