package irvine.oeis.a368;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A368551 Decimal expansion of 6*gamma/Pi^2 - 72*zeta'(2)/Pi^4.
 * @author Gregory Morse
 */
public class A368551 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A368551() {
    super(1, CR.GAMMA.add(new PrimeLogSum(2, false).multiply(2)).divide(Zeta.zeta(2)));
  }
}
