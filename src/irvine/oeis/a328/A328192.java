package irvine.oeis.a328;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A328192 Simple continued fraction expansion of Pi/5.
 * @author Gregory Morse
 */
public class A328192 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A328192() {
    super(0, CR.PI.divide(5));
  }
}
