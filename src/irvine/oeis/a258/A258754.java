package irvine.oeis.a258;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258754 Decimal expansion of Ls_8(Pi), the value of the 8th basic generalized log-sine integral at Pi.
 * @author Gregory Morse
 */
public class A258754 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258754() {
    super(4, CR.valueOf(2835).divide(4).multiply(CR.PI).multiply(Zeta.zeta(7))
      .add(CR.valueOf(315).divide(8).multiply(CR.PI.pow(3)).multiply(Zeta.zeta(5)))
      .add(CR.valueOf(133).divide(32).multiply(CR.PI.pow(5)).multiply(Zeta.zeta(3))));
  }
}
