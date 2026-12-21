package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399279 Decimal expansion of Sum_{k&gt;=1} H(4*k)/k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A399279 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399279() {
    super(1, Zeta.zeta(3).multiply(67).divide(8).subtract(CR.PI.multiply(2).multiply(new A006752().getCR())));
  }
}
