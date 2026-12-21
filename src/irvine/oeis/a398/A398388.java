package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398388 Decimal expansion of Sum_{k&gt;=1} binomial(2*k,k) * H(k)^2 / (k^2 * 4^k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398388 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398388() {
    super(1, CR.valueOf(-14).multiply(Zeta.zeta(4))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)))
      .subtract(CR.LOG2.square().multiply(8).multiply(Zeta.zeta(2)))
      .add(CR.LOG2.pow(4).multiply(4).divide(3))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(32)));
  }
}
