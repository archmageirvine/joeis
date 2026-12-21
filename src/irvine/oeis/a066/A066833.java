package irvine.oeis.a066;

import irvine.oeis.a065.A065415;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A066833 Continued fraction expansion of Product_{p prime} (1 - 1/(p^4 - p^3)).
 * @author Gregory Morse
 */
public class A066833 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A066833() {
    super(0, new A065415().getCR());
  }
}
