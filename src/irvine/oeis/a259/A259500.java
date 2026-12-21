package irvine.oeis.a259;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A259500 Decimal expansion of theta_3(i/sqrt(7)), an explicit particular value of the cubic theta function theta_3.
 * @author Gregory Morse
 */
public class A259500 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A259500() {
    super(1, CR.HALF.multiply(CR.FIVE
        .add(CR.valueOf(21).sqrt())).multiply(CR.HALF.multiply(CR.THREE.sqrt()
          .add(CR.SEVEN.sqrt())).sqrt())
      .subtract(CR.THREE.pow(CR.SEVEN.divide(4)).divide(2)).sqrt().multiply(CrFunctions.GAMMA.cr(CR.ONE.divide(7))).multiply(CrFunctions.GAMMA.cr(CR.TWO.divide(7))).multiply(CrFunctions.GAMMA.cr(CR.FOUR.divide(7))).divide(CR.TWO.pow(CR.FIVE.divide(2)).multiply(CR.THREE.pow(CR.ONE.divide(8))).multiply(CR.SEVEN.pow(CR.NEG_ONE.divide(4))).multiply(CR.PI.square())));
  }
}
