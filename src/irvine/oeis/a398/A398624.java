package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398624 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * AH(k) * H(2*k) / k^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number, and H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398624 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398624() {
    super(1, CR.LOG2.pow(4).multiply(5).divide(48)
      .subtract(CR.LOG2.square().multiply(5).multiply(Zeta.zeta(2)).divide(8))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .subtract(Zeta.zeta(4).multiply(77).divide(32))
      .add(CR.LOG2.multiply(CR.PI).multiply(new A006752().getCR()))
      .subtract(new A006752().getCR().square().multiply(2))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(5).divide(2)));
  }
}
