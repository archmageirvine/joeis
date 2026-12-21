package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396743 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(k)*H(k,2)/k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number and H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A396743 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396743() {
    super(0, Zeta.zeta(5).multiply(23).divide(8)
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(4))
      .add(CR.LOG2.pow(3).multiply(2).multiply(Zeta.zeta(2)).divide(3))
      .add(Zeta.zeta(2).multiply(15).multiply(Zeta.zeta(3)).divide(16))
      .subtract(CR.LOG2.pow(5).multiply(2).divide(15))
      .subtract(CR.LOG2.multiply(4).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .subtract(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(4)));
  }
}
