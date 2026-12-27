package irvine.oeis.a253;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A253182 The continued fraction expansion of e! (A178394).
 * @author Gregory Morse
 */
public class A253182 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A253182() {
    super(0, CrFunctions.GAMMA.cr(CR.E.add(1)));
  }
}
