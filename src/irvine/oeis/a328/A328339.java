package irvine.oeis.a328;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A328339 Simple continued fraction expansion of Gamma(exp(gamma)+1).
 * @author Gregory Morse
 */
public class A328339 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A328339() {
    super(0, CrFunctions.GAMMA.cr(CR.GAMMA.exp().add(1)));
  }
}
