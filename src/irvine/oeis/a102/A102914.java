package irvine.oeis.a102;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A102914 Continued fraction expansion of the number in A102913.
 * @author Gregory Morse
 */
public class A102914 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A102914() {
    super(0, new A102913().getCR());
  }
}
