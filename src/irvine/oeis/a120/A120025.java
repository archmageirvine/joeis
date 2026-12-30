package irvine.oeis.a120;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A120025 Continued fraction expansion of the value of Minkowski's question mark function at the base of the natural logarithm.
 * @author Gregory Morse
 */
public class A120025 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A120025() {
    super(0, new A120026().getCR());
  }
}
