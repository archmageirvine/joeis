package irvine.oeis.a258;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258986 Decimal expansion of the multiple zeta value (Euler sum) zetamult(2,3).
 * @author Gregory Morse
 */
public class A258986 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258986() {
    super(0, CR.NINE.divide(2).multiply(Zeta.zeta(5)).subtract(Zeta.zeta(2).multiply(2).multiply(Zeta.zeta(3))));
  }
}
