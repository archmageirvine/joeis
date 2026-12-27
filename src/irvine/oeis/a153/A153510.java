package irvine.oeis.a153;

import irvine.oeis.a030.A030798;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A153510 Continued fraction for the positive solution of the equation x^x = 2.
 * @author Gregory Morse
 */
public class A153510 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A153510() {
    super(0, A030798.N);
  }
}
