package irvine.oeis.a051;

import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A051655 Continued fraction for imaginary part of first zero (in critical strip) of Riemann zeta function.
 * @author Gregory Morse
 */
public class A051655 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A051655() {
    super(0, new ZetaZero(1));
  }
}
