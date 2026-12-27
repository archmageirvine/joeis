package irvine.oeis.a119;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A119418 Continued fraction expansion of the real part of (-Exp[ -1])^(-Exp[ -1]).
 * @author Gregory Morse
 */
public class A119418 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A119418() {
    super(0, CR.E.inverse().exp().multiply(CR.PI.divide(CR.E).cos()));
  }
}
