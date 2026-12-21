package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403354 Decimal expansion of Sum_{k&gt;=2} floor(k/2) * zeta(k) / (k*2^(2*k)).
 * @author Gregory Morse
 */
public class A403354 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403354() {
    super(0, CrFunctions.GAMMA.cr(CR.ONE.divide(4)).log().multiply(2)
      .add(CR.GAMMA.divide(2))
      .subtract(CR.PI.divide(4))
      .subtract(CR.PI.multiply(2).log()).divide(4));
  }
}
