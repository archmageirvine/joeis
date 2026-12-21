package irvine.oeis.a366;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A366019 Decimal expansion of the average distance between two points in a regular tetrahedron of unit volume.
 * @author Gregory Morse
 */
public class A366019 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A366019() {
    super(0, CR.THREE.pow(CR.ONE_THIRD).multiply(CR.SQRT2.divide(7)
        .subtract(CR.PI.multiply(37).divide(315))
        .add(CR.FOUR.divide(15).multiply(ComputableReals.SINGLETON.atan(CR.SQRT2)))
        .add(CR.THREE.log().multiply(113).divide(CR.SQRT2.multiply(210)))));
  }
}
