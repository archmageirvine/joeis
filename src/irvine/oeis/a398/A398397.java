package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398397 Decimal expansion of Sum_{k&gt;=1} 4^k * H(k,2) / (k^2 * binomial(2*k,k)), where H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398397 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398397() {
    super(1, Zeta.zeta(4).negate()
      .add(CR.LOG2.square().multiply(4).multiply(Zeta.zeta(2)))
      .add(CR.LOG2.pow(4).divide(3))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(8)));
  }
}
