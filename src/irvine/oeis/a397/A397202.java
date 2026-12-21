package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397202 Decimal expansion of Sum_{k&gt;=1} AH(k)/(2*k+1)^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A397202 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397202() {
    super(0, CR.PI.multiply(new A006752().getCR()).divide(2)
      .add(CR.LOG2.multiply(3).multiply(Zeta.zeta(2)).divide(4))
      .subtract(Zeta.zeta(3).multiply(7).divide(4)));
  }
}
