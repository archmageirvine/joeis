package irvine.oeis.a233;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A233033 Decimal expansion of Sum_{n&gt;=1} (-1)^(n-1)*H(n)/n^3 where H(n) is the n-th harmonic number.
 * @author Gregory Morse
 */
public class A233033 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A233033() {
    super(0, CR.PI.pow(4).multiply(11).divide(360)
      .add(CR.PI.square().multiply(CR.LOG2.square()).divide(12))
      .subtract(CR.LOG2.pow(4).divide(12))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2))
      .subtract(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(4)));
  }
}
