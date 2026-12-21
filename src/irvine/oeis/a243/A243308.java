package irvine.oeis.a243;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A243308 Decimal expansion of h_3, a constant related to certain evaluations of the gamma function from elliptic integrals.
 * @author Gregory Morse
 */
public class A243308 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A243308() {
    super(1, CR.THREE.pow(CR.ONE.divide(4)).multiply(CrFunctions.GAMMA.cr(CR.ONE_THIRD).pow(3)).divide(CR.TWO.pow(CR.ONE_THIRD).multiply(2).multiply(CR.PI.square())));
  }
}
