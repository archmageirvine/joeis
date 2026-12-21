package irvine.oeis.a258;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258989 Decimal expansion of the multiple zeta value (Euler sum) zetamult(2,4).
 * @author Gregory Morse
 */
public class A258989 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258989() {
    super(0, CR.valueOf(25).divide(12).multiply(Zeta.zeta(6)).subtract(Zeta.zeta(3).square()));
  }
}
