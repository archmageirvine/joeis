package irvine.oeis.a258;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258988 Decimal expansion of the multiple zeta value (Euler sum) zetamult(4,3).
 * @author Gregory Morse
 */
public class A258988 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258988() {
    super(0, Zeta.zeta(7).multiply(17).subtract(Zeta.zeta(2).multiply(10).multiply(Zeta.zeta(5))));
  }
}
