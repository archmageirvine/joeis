package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397203 Decimal expansion of Sum_{k&gt;=1} AH(k)/(2*k+1)^3, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A397203 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397203() {
    super(0, new A006752().getCR().square()
      .subtract(Zeta.zeta(4).multiply(45).divide(32))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(8)));
  }
}
