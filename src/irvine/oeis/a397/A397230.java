package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397230 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * AH(2*k,2)/k, where AH(k,2) = A119682(k)/A334580(k) is the k-th alternating harmonic (or skew-harmonic) number of order 2.
 * @author Gregory Morse
 */
public class A397230 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397230() {
    super(0, Zeta.zeta(3).multiply(3).divide(2)
      .add(CR.LOG2.multiply(Zeta.zeta(2)).divide(8))
      .subtract(CR.PI.multiply(new A006752().getCR()).divide(2)));
  }
}
