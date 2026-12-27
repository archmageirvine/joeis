package irvine.oeis.a179;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A179946 Continued fraction for gamma^gamma.
 * @author Gregory Morse
 */
public class A179946 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A179946() {
    super(0, CR.GAMMA.pow(CR.GAMMA));
  }
}
