package irvine.oeis.a212;

import irvine.oeis.a074.A074760;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A212316 Continued fraction expansion A074760.
 * @author Gregory Morse
 */
public class A212316 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A212316() {
    super(0, new A074760().getCR());
  }
}
