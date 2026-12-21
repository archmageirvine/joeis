package irvine.oeis.a381;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A381657 Decimal expansion of the multiple zeta value (Euler sum) zetamult(4, 1, 1).
 * @author Gregory Morse
 */
public class A381657 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A381657() {
    super(0, Zeta.zeta(6).multiply(23).divide(16).subtract(Zeta.zeta(3).square()));
  }
}
