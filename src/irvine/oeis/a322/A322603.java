package irvine.oeis.a322;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A322603 Continued fraction for sinh(gamma).
 * @author Gregory Morse
 */
public class A322603 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A322603() {
    super(0, CR.GAMMA.sinh());
  }
}
