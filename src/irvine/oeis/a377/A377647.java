package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A377647 Decimal expansion of Pi^4/15 + Pi^2*log(2)^2/4 - log(2)^4/4 - 21*log(2)*zeta(3)/4 - 6*Li_4(1/2).
 * @author Gregory Morse
 */
public class A377647 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A377647() {
    super(0, CR.PI.pow(4).divide(15)
      .add(CR.PI.square().multiply(CR.LOG2.square()).divide(4))
      .subtract(CR.LOG2.pow(4).divide(4))
      .subtract(CR.LOG2.multiply(21).multiply(Zeta.zeta(3)).divide(4))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(6)));
  }
}
