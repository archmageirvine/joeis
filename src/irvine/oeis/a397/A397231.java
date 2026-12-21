package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397231 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * AH(2*k,3)/k, where AH(k,3) = A136675(k)/A334582(k) is the k-th alternating harmonic (or skew-harmonic) number of order 3.
 * @author Gregory Morse
 */
public class A397231 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397231() {
    super(0, CR.LOG2.multiply(3).multiply(Zeta.zeta(3)).divide(32)
      .add(Zeta.zeta(4).multiply(161).divide(128))
      .subtract(new A006752().getCR().square()));
  }
}
