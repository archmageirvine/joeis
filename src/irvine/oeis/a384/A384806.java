package irvine.oeis.a384;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A384806 Simple continued fraction expansion of arctan(1/2)/Pi.
 * @author Gregory Morse
 */
public class A384806 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A384806() {
    super(0, ComputableReals.SINGLETON.atan(CR.ONE.shiftRight(1)).divide(CR.PI));
  }
}
