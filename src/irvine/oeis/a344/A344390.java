package irvine.oeis.a344;

import irvine.oeis.a073.A073084;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A344390 Continued fraction for A073084, the constant LambertW(log(sqrt(2)))/log(sqrt(2)).
 * @author Gregory Morse
 */
public class A344390 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A344390() {
    super(0, new A073084().getCR());
  }
}
