package irvine.oeis.a177;

import irvine.oeis.a385.A385253;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A177969 Continued fraction of Ai(1) (where Ai is the first Airy function).
 * @author Gregory Morse
 */
public class A177969 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A177969() {
    super(0, new A385253().getCR());
  }
}
