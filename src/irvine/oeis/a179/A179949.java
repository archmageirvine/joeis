package irvine.oeis.a179;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A179949 Continued fraction for sqrt(gamma).
 * @author Gregory Morse
 */
public class A179949 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A179949() {
    super(0, CR.GAMMA.sqrt());
  }
}
