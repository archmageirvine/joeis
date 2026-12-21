package irvine.oeis.a256;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A256576 Decimal expansion of Ramanujan's constant G(1) = Sum_{r&gt;=1} 1/(2r^3)*(1 + 1/3 + ... + 1/(2r-1)).
 * @author Gregory Morse
 */
public class A256576 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A256576() {
    super(0, CR.valueOf(-53).multiply(Zeta.zeta(4)).divide(64)
      .add(Zeta.zeta(3).multiply(7).multiply(CR.LOG2).divide(8))
      .subtract(Zeta.zeta(2).multiply(CR.LOG2.square()).divide(4))
      .add(CR.LOG2.pow(4).divide(24))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF)));
  }
}
