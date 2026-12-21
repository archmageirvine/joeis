package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399282 Decimal expansion of Sum_{k&gt;=1} AH(4*k-2)/(2*k-1)^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A399282 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399282() {
    super(0, CR.PI.multiply(new A006752().getCR()).divide(2).subtract(Zeta.zeta(3).multiply(21).divide(32)));
  }
}
