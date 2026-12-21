package irvine.oeis.a066;

import irvine.oeis.a065.A065416;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A066834 Continued fraction expansion of Product_{p prime} (1 - 1/(p^5 - p^4)).
 * @author Gregory Morse
 */
public class A066834 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A066834() {
    super(0, new A065416().getCR());
  }
}
