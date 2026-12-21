package irvine.oeis.a078;

import irvine.oeis.a065.A065480;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078081 Continued fraction expansion of Product_{p prime} (1 - 1/(p^2+p-1)).
 * @author Gregory Morse
 */
public class A078081 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078081() {
    super(0, new A065480().getCR());
  }
}
