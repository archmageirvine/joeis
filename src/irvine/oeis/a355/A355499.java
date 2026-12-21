package irvine.oeis.a355;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A355499 Decimal expansion of Product_{k&gt;=1} (k - 2/3)^(1/(k - 2/3)) / k^(1/k).
 * @author Gregory Morse
 */
public class A355499 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A355499() {
    super(0, CR.THREE.pow(CR.ONE.divide(4)).multiply(CR.GAMMA.negate().divide(2).exp()).multiply(CrFunctions.GAMMA.cr(CR.ONE_THIRD).pow(3)).divide(CR.PI.square().multiply(4)).pow(CR.PI.divide(CR.THREE.sqrt())).divide(CR.THREE.pow(CR.THREE.log()
          .add(CR.GAMMA.multiply(2)).multiply(3).divide(4))));
  }
}
