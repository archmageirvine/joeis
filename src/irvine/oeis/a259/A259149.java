package irvine.oeis.a259;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259149 Decimal expansion of phi(exp(-2*Pi)), where phi(q) = Product_{n&gt;=1} (1-q^n) is the Euler modular function.
 * @author Gregory Morse
 */
public class A259149 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259149() {
    super(0, CR.PI.divide(12).exp().multiply(CrFunctions.GAMMA.cr(CR.ONE.divide(4))).divide(CR.PI.pow(CR.THREE.divide(4)).multiply(2)));
  }
}
