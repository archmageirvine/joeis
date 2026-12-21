package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396611 Decimal expansion of the mean distance from the center to the interior points of a regular octahedron of unit volume.
 * @author Gregory Morse
 */
public class A396611 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396611() {
    super(0, CR.valueOf(18)
      .subtract(CR.PI.multiply(2))
      .add(CR.SQRT2.multiply(21).multiply(ComputableReals.SINGLETON.asinh(CR.ONE))).divide(CR.SIX.pow(CR.TWO.divide(3)).multiply(24)));
  }
}
