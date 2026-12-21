package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398458 Decimal expansion of Sum_{k&gt;=1} H(k) * AH(k) / k^3, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A398458 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398458() {
    super(1, CR.LOG2.pow(3).multiply(Zeta.zeta(2)).divide(6)
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(8))
      .add(CR.LOG2.multiply(4).multiply(Zeta.zeta(4)))
      .subtract(Zeta.zeta(5).multiply(193).divide(64))
      .add(Zeta.zeta(2).multiply(3).multiply(Zeta.zeta(3)).divide(8))
      .subtract(CR.LOG2.pow(5).divide(60))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(2)));
  }
}
