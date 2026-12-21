package irvine.oeis.a392;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A392514 Decimal expansion of the average Euclidean distance between two randomly picked points, one of which is located in a unit cube and the other in an adjacent unit cube, both axis-parallel, with the two cubes sharing one common vertex.
 * @author Gregory Morse
 */
public class A392514 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A392514() {
    super(1, CR.valueOf(1422)
      .subtract(CR.SQRT2.multiply(561))
      .subtract(CR.THREE.sqrt().multiply(180))
      .subtract(CR.FIVE.sqrt().multiply(10))
      .subtract(CR.SIX.sqrt().multiply(81))
      .subtract(ComputableReals.SINGLETON.asin(CR.ONE.divide(5)).multiply(1344))
      .add(ComputableReals.SINGLETON.atan(CR.ONE_THIRD).multiply(2688))
      .add(CR.PHI.log().multiply(672))
      .add(CR.TWO
        .add(CR.THREE.sqrt()).log().multiply(1260))
      .add(CR.ONE
        .add(CR.SIX.sqrt()).divide(CR.FIVE.sqrt()).log().multiply(735))
      .add(ComputableReals.SINGLETON.asin(CR.FOUR.divide(5)).multiply(84))
      .subtract(ComputableReals.SINGLETON.asin(CR.TWO.divide(5).sqrt()).multiply(168))
      .subtract(CR.ONE
        .add(CR.SQRT2).log().multiply(693))
      .add(CR.TWO
        .add(CR.FIVE.sqrt()).log().multiply(21))
      .add(CR.SQRT2
        .add(CR.THREE.sqrt()).log().multiply(168))
      .subtract(CR.LOG2.multiply(1344))
      .subtract(CR.FIVE.log().multiply(735).divide(2)).divide(210)
      .subtract(CR.PI));
  }
}
