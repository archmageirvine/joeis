package irvine.oeis.a066;

import irvine.math.cr.StieltjesGamma;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A066036 Continued fraction expansion of StieltjesGamma[1].
 * @author Gregory Morse
 */
public class A066036 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A066036() {
    super(0, new StieltjesGamma(1).abs());
  }
}
