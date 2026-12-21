package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398410 Decimal expansion of Sum_{k&gt;=1} H(k) * H(k/2) / k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(x) is the harmonic number for the real value x.
 * @author Gregory Morse
 */
public class A398410 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398410() {
    super(1, Zeta.zeta(4).multiply(97).divide(16)
      .subtract(CR.LOG2.multiply(21).multiply(Zeta.zeta(3)).divide(8))
      .add(CR.LOG2.square().multiply(3).multiply(Zeta.zeta(2)).divide(4))
      .subtract(CR.LOG2.pow(4).divide(8))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(3)));
  }
}
