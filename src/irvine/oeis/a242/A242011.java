package irvine.oeis.a242;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A242011 Decimal expansion of Sum_{k&gt;=0} (-1)^k*(log(4k+1)/(4k+1)+log(4k+3)/(4k+3)).
 * @author Gregory Morse
 */
public class A242011 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A242011() {
    super(0, CR.PI.divide(CR.SQRT2.multiply(2)).multiply(CrFunctions.GAMMA.cr(CR.ONE.divide(8)).multiply(CrFunctions.GAMMA.cr(CR.THREE.divide(8))).divide(CrFunctions.GAMMA.cr(CR.FIVE.divide(8)).multiply(CrFunctions.GAMMA.cr(CR.SEVEN.divide(8)))).log()
        .subtract(CR.GAMMA
          .add(CR.PI.multiply(2).log()))));
  }
}
