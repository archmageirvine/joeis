package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398627 Decimal expansion of Sum_{k&gt;=1} 2^(2*k)/(k^5 * binomial(2*k,k)).
 * @author Gregory Morse
 */
public class A398627 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398627() {
    super(1, CR.LOG2.pow(5).multiply(2).divide(15)
      .add(CR.LOG2.pow(3).multiply(8).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.multiply(19).multiply(Zeta.zeta(4)).divide(2))
      .add(Zeta.zeta(2).multiply(6).multiply(Zeta.zeta(3)))
      .add(Zeta.zeta(5).multiply(31).divide(8))
      .subtract(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(16)));
  }
}
