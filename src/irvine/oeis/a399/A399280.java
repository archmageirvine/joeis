package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399280 Decimal expansion of Sum_{k&gt;=1} AH(4*k)/k^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A399280 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399280() {
    super(1, Zeta.zeta(3).multiply(45).divide(8).subtract(CR.PI.multiply(2).multiply(new A006752().getCR())));
  }
}
