package irvine.oeis.a259;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259150 Decimal expansion of phi(exp(-4*Pi)), where phi(q) = Product_{n&gt;=1} (1-q^n) is the Euler modular function.
 * @author Gregory Morse
 */
public class A259150 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259150() {
    super(0, CR.PI.divide(6).exp().multiply(CrFunctions.GAMMA.cr(CR.ONE.divide(4))).divide(CR.TWO.pow(CR.valueOf(11).divide(8)).multiply(CR.PI.pow(CR.THREE.divide(4)))));
  }
}
