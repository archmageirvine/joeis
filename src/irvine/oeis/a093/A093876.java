package irvine.oeis.a093;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A093876 Continued fraction expansion of fourth root of 9.1.
 * @author Gregory Morse
 */
public class A093876 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A093876() {
    super(0, CR.valueOf(91).divide(10).sqrt().sqrt());
  }
}
