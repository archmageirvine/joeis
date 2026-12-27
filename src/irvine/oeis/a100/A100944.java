package irvine.oeis.a100;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A100944 Continued fraction of constant in A100943: positive solution of y^2-y-e=0.
 * @author Gregory Morse
 */
public class A100944 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A100944() {
    super(0, new A100943().getCR());
  }
}
