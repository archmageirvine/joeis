package irvine.oeis.a263;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A263809 Decimal expansion of C_{1/2}, a constant related to Kolmogorov's inequalities.
 * @author Gregory Morse
 */
public class A263809 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A263809() {
    super(1, CrFunctions.GAMMA.cr(CR.ONE.divide(4)).square().divide(CR.PI.multiply(CrFunctions.GAMMA.cr(CR.THREE.divide(4)).square())));
  }
}
