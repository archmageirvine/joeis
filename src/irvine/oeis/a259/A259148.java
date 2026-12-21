package irvine.oeis.a259;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259148 Decimal expansion of phi(exp(-Pi)), where phi(q) = Product_{n&gt;=1} (1-q^n) is the Euler modular function.
 * @author Gregory Morse
 */
public class A259148 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259148() {
    super(0, CR.PI.divide(24).exp().multiply(CrFunctions.GAMMA.cr(CR.ONE.divide(4))).divide(CR.TWO.pow(CR.SEVEN.divide(8))).divide(CR.PI.pow(CR.THREE.divide(4))));
  }
}
