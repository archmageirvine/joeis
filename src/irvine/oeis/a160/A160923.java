package irvine.oeis.a160;

import irvine.math.cr.CR;
import irvine.oeis.a070.A070769;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A160923 Continued fraction for 1/6 + Soldner's constant.
 * @author Gregory Morse
 */
public class A160923 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A160923() {
    super(0, new A070769().getCR().add(CR.ONE.divide(6)));
  }
}
