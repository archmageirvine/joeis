package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396610 Decimal expansion of the mean distance from the center to the interior points of a regular tetrahedron of unit volume.
 * @author Gregory Morse
 */
public class A396610 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396610() {
    super(0, CR.THREE.sqrt().multiply(18)
      .subtract(CR.PI)
      .add(CR.SQRT2.multiply(15).multiply(ComputableReals.SINGLETON.asinh(CR.SQRT2))).divide(CR.THREE.pow(CR.TWO.divide(3)).multiply(48)));
  }
}
