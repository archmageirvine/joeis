package irvine.oeis.a258;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258984 Decimal expansion of the multiple zeta value (Euler sum) zetamult(4,2).
 * @author Gregory Morse
 */
public class A258984 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258984() {
    super(0, Zeta.zeta(3).square().subtract(CR.FOUR.divide(3).multiply(Zeta.zeta(6))));
  }
}
