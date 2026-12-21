package irvine.oeis.a078;

import irvine.oeis.a065.A065472;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078091 Continued fraction for constant defined in A065472.
 * @author Gregory Morse
 */
public class A078091 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078091() {
    super(0, new A065472().getCR());
  }
}
