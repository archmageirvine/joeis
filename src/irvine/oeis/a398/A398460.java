package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398460 Decimal expansion of Sum_{k&gt;=1} H(k) * AH(k,2) / k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and AH(k,2) = A119682(k)/A334580(k) is the k-th alternating harmonic (or skew-harmonic) number of order 2.
 * @author Gregory Morse
 */
public class A398460 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398460() {
    super(1, Zeta.zeta(5).multiply(29).divide(64)
      .subtract(Zeta.zeta(2).multiply(5).multiply(Zeta.zeta(3)).divide(4))
      .add(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(4))
      .subtract(CR.LOG2.pow(3).multiply(2).multiply(Zeta.zeta(2)).divide(3))
      .add(CR.LOG2.pow(5).multiply(2).divide(15))
      .add(CR.LOG2.multiply(4).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(4)));
  }
}
