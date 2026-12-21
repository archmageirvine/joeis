package irvine.oeis.a259;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259147 Decimal expansion of phi(exp(-Pi/2)), where phi(q) = Product_{n&gt;=1} (1-q^n) is the Euler modular function.
 * @author Gregory Morse
 */
public class A259147 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259147() {
    super(0, CR.SQRT2
      .subtract(1).pow(CR.ONE.divide(4)).multiply(CR.PI.divide(48).exp()).multiply(CrFunctions.GAMMA.cr(CR.ONE.divide(4))).divide(CR.TWO.pow(CR.valueOf(13).divide(16)).multiply(CR.PI.pow(CR.THREE.divide(4)))));
  }
}
