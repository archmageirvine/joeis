package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398399 Decimal expansion of Sum_{k&gt;=1} 4^k * H(2*k) / (k^3 * binomial(2*k,k)), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398399 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398399() {
    super(1, Zeta.zeta(4).multiply(65).divide(8)
      .add(CR.LOG2.square().multiply(8).multiply(Zeta.zeta(2)))
      .subtract(CR.LOG2.pow(4).multiply(5).divide(6))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(20)));
  }
}
