package irvine.oeis.a114;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A114603 Decimal expansion of constant appearing in asymptotic variance of estimator for Pi in the Buffon-Laplace needle problem on a triangular grid with l/d=1.
 * @author Gregory Morse
 */
public class A114603 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A114603() {
    super(0, CR.THREE.sqrt().multiply(3)
      .subtract(CR.PI.multiply(4)).multiply(2).multiply(CR.THREE.sqrt().multiply(3)
        .subtract(CR.PI)).multiply(CR.PI.square()).multiply(CR.valueOf(-8)
        .add(CR.THREE.sqrt())
        .add(CR.PI.multiply(2))).multiply(CR.valueOf(-24)
        .add(CR.THREE.sqrt().multiply(3))
        .add(CR.PI.multiply(5))).divide(CR.valueOf(-3618)
        .add(CR.THREE.sqrt().multiply(864))
        .add(CR.PI.multiply(828))
        .add(CR.THREE.sqrt().multiply(354).multiply(CR.PI))
        .subtract(CR.PI.square().multiply(269))
        .add(CR.THREE.sqrt().multiply(32).multiply(CR.PI.square())).multiply(3)));
  }
}
