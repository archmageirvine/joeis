package irvine.oeis.a375;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A375369 Decimal expansion of zeta'(2)/(2*Pi^2) + zeta(3)/(4*Pi^2) + log(2*Pi)/12 -gamma/12.
 * @author Gregory Morse
 */
public class A375369 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A375369() {
    super(0, Zeta.zeta(3).multiply(3).divide(CR.PI.square()).add(CR.PI.multiply(2).log())
      .subtract(CR.GAMMA).subtract(new PrimeLogSum(2, false)).divide(12));
  }
}
