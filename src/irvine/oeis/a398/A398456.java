package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398456 Decimal expansion of Sum_{k&gt;=1} H(k) * H(2*k,2) / k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398456 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398456() {
    super(1, Zeta.zeta(2).multiply(23).multiply(Zeta.zeta(3)).divide(8)
      .subtract(Zeta.zeta(5).multiply(581).divide(32))
      .subtract(CR.LOG2.pow(3).multiply(8).multiply(Zeta.zeta(2)).divide(3))
      .add(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)))
      .add(CR.LOG2.pow(5).multiply(8).divide(15))
      .add(CR.LOG2.multiply(16).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(16)));
  }
}
