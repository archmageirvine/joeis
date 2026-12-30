package irvine.oeis.a212;

import irvine.oeis.a355.A355417;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A212305 Continued fraction expansion of Pi + Euler gamma or Euler-Mascheroni Constant.
 * @author Gregory Morse
 */
public class A212305 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A212305() {
    super(0, new A355417().getCR());
  }
}
