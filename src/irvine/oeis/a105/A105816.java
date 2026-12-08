package irvine.oeis.a105;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A105816 Continued fraction expansion of the semiprime nested radical (A105815).
 * @author Gregory Morse
 */
public class A105816 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A105816() {
    super(0, new A105815().getCR());
  }
}
