package irvine.oeis.a309;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A309207 Continued fraction expansion of (3 tanh (3 tanh (3 tanh (...)))).
 * @author Gregory Morse
 */
public class A309207 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A309207() {
    super(0, new A309211().getCR());
  }
}
