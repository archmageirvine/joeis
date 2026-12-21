package irvine.oeis.a273;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A273959 Decimal expansion of 'C', an auxiliary constant defined by D. Broadhurst and related to Bessel moments (see the referenced paper about the elliptic integral evaluations of Bessel moments).
 * @author Gregory Morse
 */
public class A273959 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A273959() {
    super(0, CrFunctions.GAMMA.cr(CR.ONE.divide(15)).multiply(CrFunctions.GAMMA.cr(CR.TWO.divide(15))).multiply(CrFunctions.GAMMA.cr(CR.FOUR.divide(15))).multiply(CrFunctions.GAMMA.cr(CR.EIGHT.divide(15))).divide(CR.FIVE.sqrt().multiply(240).multiply(CR.PI.square())));
  }
}
