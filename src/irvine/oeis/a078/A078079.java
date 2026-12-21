package irvine.oeis.a078;

import irvine.oeis.a065.A065478;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078079 Continued fraction expansion of Product_{p prime}(1 - p/(p^3-1)).
 * @author Gregory Morse
 */
public class A078079 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078079() {
    super(0, new A065478().getCR());
  }
}
