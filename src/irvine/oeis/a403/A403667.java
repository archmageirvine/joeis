package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403667 Decimal expansion of (1701*zeta(3) - 1966)/(81*Pi^4).
 * @author Gregory Morse
 */
public class A403667 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403667() {
    super(0, Zeta.zeta(3).multiply(1701).subtract(1966).divide(CR.PI.pow(4).multiply(81)));
  }
}
