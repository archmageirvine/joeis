package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396612 Decimal expansion of the mean distance from the center to the interior points of a regular dodecahedron of unit volume.
 * @author Gregory Morse
 */
public class A396612 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396612() {
    super(0, CR.THREE.sqrt().divide(4)
      .subtract(CR.FIVE.sqrt().multiply(11)
        .add(25).multiply(CR.PI).divide(600))
      .add(CR.FIVE.divide(4)
        .add(CR.THREE.divide(CR.FIVE.sqrt())).multiply(ComputableReals.SINGLETON.asinh(CR.THREE.divide(2)
            .subtract(CR.FIVE.sqrt().divide(2))))).divide(CR.FIVE
        .add(CR.FIVE.sqrt()).multiply(2).pow(CR.ONE_THIRD)));
  }
}
