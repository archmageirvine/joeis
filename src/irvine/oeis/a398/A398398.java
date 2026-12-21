package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398398 Decimal expansion of Sum_{k&gt;=1} 4^k * H(k)^2 / (k^2 * binomial(2*k,k)), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398398 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398398() {
    super(2, Zeta.zeta(4).multiply(81).divide(2)
      .add(CR.LOG2.square().multiply(12).multiply(Zeta.zeta(2)))
      .subtract(CR.LOG2.pow(4))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(24)));
  }
}
