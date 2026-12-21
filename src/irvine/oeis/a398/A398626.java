package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398626 Decimal expansion of Sum_{k&gt;=1} 2^(2*k)/(k^4 * binomial(2*k,k)).
 * @author Gregory Morse
 */
public class A398626 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398626() {
    super(1, CR.LOG2.pow(4).divide(3)
      .add(CR.LOG2.square().multiply(4).multiply(Zeta.zeta(2)))
      .subtract(Zeta.zeta(4).multiply(19).divide(4))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(8)));
  }
}
