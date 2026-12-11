package irvine.oeis.a339;

import irvine.oeis.a249.A249270;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A339306 Continued fraction expansion of the constant defined in A249270.
 * @author Gregory Morse
 */
public class A339306 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A339306() {
    super(0, new A249270().getCR());
  }
}
