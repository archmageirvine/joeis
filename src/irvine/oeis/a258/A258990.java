package irvine.oeis.a258;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258990 Decimal expansion of the multiple zeta value (Euler sum) zetamult(3,4).
 * @author Gregory Morse
 */
public class A258990 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258990() {
    super(0, Zeta.zeta(2).multiply(10).multiply(Zeta.zeta(5)).add(Zeta.zeta(3).multiply(Zeta.zeta(4))).subtract(Zeta.zeta(7).multiply(18)));
  }
}
