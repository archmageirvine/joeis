package irvine.oeis.a245;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A245238 Decimal expansion of the Dickman function evaluated at 1/4.
 * @author Gregory Morse
 */
public class A245238 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A245238() {
    super(0, CR.ONE
      .subtract(CR.FOUR.log())
      .add(CrFunctions.POLYLOG.cr(2, CR.ONE.divide(4)))
      .add(CR.LOG2.square().multiply(2))
      .subtract(CR.PI.square().divide(12))
      .subtract(CrFunctions.POLYLOG.cr(3, CR.ONE.divide(4)))
      .subtract(CrFunctions.POLYLOG.cr(2, CR.ONE.divide(4)).multiply(CR.LOG2))
      .subtract(CR.TWO.divide(3).multiply(CR.LOG2.pow(3)))
      .add(Zeta.zeta(3).multiply(13).divide(24)));
  }
}
