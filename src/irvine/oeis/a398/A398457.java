package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398457 Decimal expansion of Sum_{k&gt;=1} H(2*k) * H(k,2) / (2*k+1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398457 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398457() {
    super(0, Zeta.zeta(5).multiply(713).divide(64)
      .subtract(Zeta.zeta(2).multiply(21).multiply(Zeta.zeta(3)).divide(16))
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .add(CR.LOG2.pow(3).multiply(4).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.pow(5).multiply(4).divide(15))
      .subtract(CR.LOG2.multiply(8).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .subtract(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(8)));
  }
}
