package irvine.oeis.a258;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A258987 Decimal expansion of the multiple zeta value (Euler sum) zetamult(3,3).
 * @author Gregory Morse
 */
public class A258987 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A258987() {
    super(0, CR.HALF.multiply(Zeta.zeta(3).square()).subtract(CR.HALF.multiply(Zeta.zeta(6))));
  }
}
