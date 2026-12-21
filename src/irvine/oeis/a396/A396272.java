package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396272 Decimal expansion of the probability that if three pennies are piled up at random on a horizontal plane the pile will not fall down.
 * @author Gregory Morse
 */
public class A396272 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396272() {
    super(0, CR.ONE.divide(16)
      .subtract(CR.THREE.divide(CR.PI.multiply(16)).multiply(CR.THREE.divide(16).multiply(CR.valueOf(15).sqrt())
          .subtract(ComputableReals.SINGLETON.asin(CR.ONE.divide(4)).multiply(2)))));
  }
}
