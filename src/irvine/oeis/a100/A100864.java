package irvine.oeis.a100;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A100864 Continued fraction expansion of the square of the constant (A100338) which has the continued fraction equal to A006519 (highest power of 2 dividing n).
 * @author Gregory Morse
 */
public class A100864 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A100864() {
    super(1, new A100863().getCR());
  }
}
