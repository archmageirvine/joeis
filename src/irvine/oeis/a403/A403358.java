package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403358 Decimal expansion of Sum_{k&gt;=2} floor(k/2) * (zeta(k) - 1) / (k * 2^(2*k)).
 * @author Gregory Morse
 */
public class A403358 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403358() {
    super(0, CrFunctions.GAMMA.cr(CR.ONE.divide(4)).log()
      .add(CR.GAMMA.divide(4))
      .add(ComputableReals.SINGLETON.atanh(CR.ONE.divide(4)))
      .subtract(CR.PI.divide(8))
      .subtract(CR.ONE_THIRD)
      .subtract(CR.PI.multiply(2).log().divide(2)).divide(2));
  }
}
