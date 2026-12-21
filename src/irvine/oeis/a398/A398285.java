package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398285 Decimal expansion of Sum_{k&gt;=1} (-1)^k * (H(k)^4 - H(k,2)^2)/k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398285 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398285() {
    super(0, Zeta.zeta(2).multiply(2).multiply(Zeta.zeta(3))
      .subtract(Zeta.zeta(5).multiply(11))
      .add(CR.LOG2.pow(3).multiply(2).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.square().multiply(9).multiply(Zeta.zeta(3)).divide(4))
      .add(CR.LOG2.multiply(9).multiply(Zeta.zeta(4)).divide(2))
      .subtract(CR.LOG2.pow(5).divide(10))
      .add(CR.LOG2.multiply(4).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(8)));
  }
}
