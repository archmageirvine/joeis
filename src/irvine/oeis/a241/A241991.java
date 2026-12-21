package irvine.oeis.a241;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A241991 Decimal expansion of the infinite product for n &gt;= 1 of (1+1/n^2)^(n^2)/e.
 * @author Gregory Morse
 */
public class A241991 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A241991() {
    super(0, CR.HALF
      .add(CR.PI.multiply(2).divide(3))
      .subtract(Zeta.zeta(3).divide(CR.PI.square().multiply(2)))
      .add(CrFunctions.POLYLOG.cr(3, CR.valueOf(-2).multiply(CR.PI).exp()).divide(CR.PI.square().multiply(2)))
      .add(CrFunctions.POLYLOG.cr(2, CR.valueOf(-2).multiply(CR.PI).exp()).divide(CR.PI)).exp().divide(2).divide(CR.PI.sinh()));
  }
}
