package irvine.oeis.a100;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A100942 Continued fraction of constant in A100941: solution of y^2-y-Pi=0.
 * @author Gregory Morse
 */
public class A100942 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A100942() {
    super(0, new A100941().getCR());
  }
}
