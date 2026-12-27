package irvine.oeis.a379;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A379751 Decimal expansion of Ni_3 = gamma/4 - log(2*Pi)/2 - 3*zeta'(-1) + 3*zeta'(-2) + 7/12, where gamma = A001620.
 * @author Gregory Morse
 */
public class A379751 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A379751() {
    super(0, CR.GAMMA.multiply(2).subtract(CR.PI.multiply(2).log()).add(new PrimeLogSum(2, false))
      .subtract(Zeta.zeta(3).multiply(3).divide(CR.PI.square())).divide(4).add(CR.ONE_THIRD));
  }
}
