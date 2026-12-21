package irvine.oeis.a392;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A392512 Decimal expansion of the average Euclidean distance between two randomly chosen points, one of which is located in a unit cube and the other in an adjacent unit cube, with the two cubes sharing a common face.
 * @author Gregory Morse
 */
public class A392512 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A392512() {
    super(1, CR.valueOf(496)
      .subtract(CR.SQRT2.multiply(85))
      .add(CR.THREE.sqrt().multiply(36))
      .subtract(CR.FIVE.sqrt().multiply(20))
      .subtract(CR.SIX.sqrt().multiply(81))
      .add(CR.PI.multiply(42))
      .subtract(ComputableReals.SINGLETON.asin(CR.ONE.divide(5)).multiply(1344))
      .add(CR.PHI.log().multiply(1344))
      .subtract(CR.TWO
        .add(CR.THREE.sqrt()).log().multiply(252))
      .add(CR.ONE
        .add(CR.SIX.sqrt()).divide(CR.FIVE.sqrt()).log().multiply(735))
      .subtract(ComputableReals.SINGLETON.atan(CR.TWO.divide(3).sqrt()).multiply(168))
      .subtract(CR.ONE
        .add(CR.SQRT2).log().multiply(105))
      .add(CR.SQRT2
        .add(CR.THREE.sqrt()).log().multiply(168))
      .add(CR.TWO
        .add(CR.FIVE.sqrt()).log().multiply(42)).divide(630));
  }
}
