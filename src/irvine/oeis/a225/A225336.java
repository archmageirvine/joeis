package irvine.oeis.a225;

import irvine.oeis.a084.A084945;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A225336 Continued fraction of the Golomb-Dickman constant.
 * @author Gregory Morse
 */
public class A225336 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A225336() {
    super(0, new A084945().getCR());
  }
}
