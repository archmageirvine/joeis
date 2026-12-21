package irvine.oeis.a078;

import irvine.oeis.a065.A065473;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078073 Continued fraction for constant defined in A065473.
 * @author Gregory Morse
 */
public class A078073 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078073() {
    super(0, new A065473().getCR());
  }
}
