package irvine.oeis.a197;

import irvine.oeis.a068.A068469;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A197080 Continued fraction for zeta(Pi).
 * @author Gregory Morse
 */
public class A197080 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A197080() {
    super(0, new A068469().getCR());
  }
}
