package irvine.oeis.a258;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258985 Decimal expansion of the multiple zeta value (Euler sum) zetamult(5,2).
 * @author Gregory Morse
 */
public class A258985 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258985() {
    super(0, Zeta.zeta(2).multiply(5).multiply(Zeta.zeta(5))
      .add(Zeta.zeta(3).multiply(2).multiply(Zeta.zeta(4)))
      .subtract(Zeta.zeta(7).multiply(11)));
  }
}
